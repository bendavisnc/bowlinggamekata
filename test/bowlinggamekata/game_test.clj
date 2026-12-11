(ns bowlinggamekata.game-test
  (:require [clojure.test :refer :all]
            [bowlinggamekata.core :refer :all])
  (:import [bowlinggamekata Game]))

(def game (atom nil))

(defn with-game [f] (reset! game (new Game)) (f))

(defn roll-many! [n pins] (doseq [_ (range n)] (.roll @game pins)))

(deftest gutter-test
  (testing "gutter game" (roll-many! 20 0) (is (= 0 (.score @game)))))

(deftest all-ones-test
  (testing "all ones" (roll-many! 20 1) (is (= 20 (.score @game)))))

;; (deftest one-spare-test
;;   (testing "one spare"
;;     (.roll @game 5)
;;     (.roll @game 5)
;;     (.roll @game 3)
;;     (roll-many! 20 0)
;;     (is (= 16 (.score @game)))))



(use-fixtures :each with-game)