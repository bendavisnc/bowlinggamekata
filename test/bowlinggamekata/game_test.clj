(ns bowlinggamekata.game-test
  (:require [clojure.test :refer :all]
            [bowlinggamekata.core :refer :all])
  (:import [bowlinggamekata Game]))

(deftest a-test
  (testing "gutter game"
    (let [game (new Game)]
      (doseq [_ (range 20)] (.roll game 0))
      (is (= 0 (.score game))))))
