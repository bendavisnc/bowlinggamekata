(ns bowlinggamekata.game-test
  (:require [bowlinggamekata.core :refer :all]
            [bowlinggamekata.game :as g]
            [bowlinggamekata.specs]
            [orchestra.spec.test :as spec-test]
            [clojure.test :refer :all]))

(def game (atom nil))

(defn with-game [f] (reset! game nil) (f))

(defn roll-many! [n pins] (swap! game (comp first (g/roll-many n pins))))

(defn roll! [pins] (swap! game (comp first (g/roll pins))))

(deftest gutter-test
  (testing "gutter game" (roll-many! 20 0) (is (= 0 (g/score @game)))))

(deftest all-ones-test
  (testing "all ones" (roll-many! 20 1) (is (= 20 (g/score @game)))))

(deftest one-spare-test
  (testing "one spare"
    (roll! 5)
    (roll! 5)
    (roll! 3)
    (roll-many! 17 0)
    (is (= 16 (g/score @game)))))

(deftest one-strike-test
  (testing "one strike"
    (roll! 10)
    (roll! 3)
    (roll! 4)
    (roll-many! 16 0)
    (is (= 24 (g/score @game)))))

(deftest perfect-game-test
  (testing "perfect game" (roll-many! 12 10) (is (= 300 (g/score @game)))))

(deftest alternating-strike-spare-test
  (testing "alternating strike spare"
    (roll! 10)
    (roll! 5)
    (roll! 5)
    (roll! 10)
    (roll! 5)
    (roll! 5)
    (roll! 10)
    (roll! 5)
    (roll! 5)
    (roll! 10)
    (roll! 5)
    (roll! 5)
    (roll! 10)
    (roll! 5)
    (roll! 5)
    (roll! 10)
    (is (= 200 (g/score @game)))))

(deftest alternating-spare-strike-test
  (testing "alternating spare strike spare"
    (roll! 5)
    (roll! 5)
    (roll! 10)
    (roll! 5)
    (roll! 5)
    (roll! 10)
    (roll! 5)
    (roll! 5)
    (roll! 10)
    (roll! 5)
    (roll! 5)
    (roll! 10)
    (roll! 5)
    (roll! 5)
    (roll! 10)
    (roll! 5)
    (roll! 5)
    (is (= 200 (g/score @game)))))

(deftest strike-ninth-frame-test
  (testing "strike ninth frame"
    (roll-many! 16 0)
    (roll! 10)
    (roll! 2)
    (roll! 3)
    (is (= 20 (g/score @game)))))







(use-fixtures :each with-game)


(spec-test/instrument)






(use-fixtures :each with-game)


(spec-test/instrument)