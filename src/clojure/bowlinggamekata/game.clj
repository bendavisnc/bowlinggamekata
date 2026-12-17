(ns bowlinggamekata.game)


(defn roll [pins] (fn [game-state] [(update game-state :rolls conj pins) nil]))

(defn roll-many
  [n pins]
  (fn [game-state]
    (if (zero? n)
      [game-state nil]
      (let [[game-state' _] ((roll pins) game-state)]
        ((roll-many (dec n) pins) game-state')))))

;!zprint {:format :skip}
(defn score
  [game-state]
  (loop [score-acc 0
         pins (vec (reverse (:rolls game-state))) ;; rolls, most recent last
         frames 0]
    (if (>= frames 10)
      score-acc
      (let [;; corner case guard for when the next two rolls are 0 and 10
            ;; we don't want that to be a spare if it's actually the last
            ;; half of one frame and the strike of the next
            is-first-roll? (zero? (mod frames 1))
            is-strike? (and is-first-roll? (= 10 (first pins)))
            is-spare? (and is-first-roll?
                           (= 10
                              (some-> (first pins)
                                      (as-> a
                                            (some-> (second pins)
                                                    (as-> b (+ a
                                                                b)))))))

            ;; if it's a strike or a spare, consider the frame done and count the three latest rolls
            ;;   a strike counts itself, the roll after, and the roll after
            ;;   a spare counts itself (a and b) and the roll after
            ;; otherwise, just count the one roll's pins, and consider it only half a frame.
            [score-acc', pins' frames'] (cond is-strike?
                                              [(+ score-acc
                                                  (apply + (subvec pins 0 3)))
                                               (vec (rest pins))
                                               (inc frames)]

                                              is-spare?
                                              [(+ score-acc
                                                  (apply + (subvec pins 0 3)))
                                               (vec (rest (rest pins)))
                                               (inc frames)]

                                              :else
                                                [(+ score-acc
                                                    (first pins))
                                                 (vec (rest pins))
                                                 (+ frames 1/2)])]
       (recur score-acc' pins' frames')))))