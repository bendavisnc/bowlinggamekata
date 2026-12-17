(ns bowlinggamekata.specs
  (:require [bowlinggamekata.game :as game]
            [clojure.spec.alpha :as spec]))


(spec/def ::pins #{0 1 2 3 4 5 6 7 8 9 10})

(spec/def ::rolls (spec/coll-of ::pins))

(spec/def ::game-state (spec/keys :req-un [::rolls]))

(spec/def ::game-state-fn
  (spec/fspec :args (spec/cat :game-state
                              ::game-state)
              :ret  (spec/cat :game-state ::game-state
                              :a          any?)))

(spec/fdef game/roll
 :args (spec/cat :pins
                 ::pins)
 :ret  ::game-state-fn)

