(ns bowlinggamekata.core
  (:require [orchestra.spec.test :as spec-test]
            [bowlinggamekata.specs]
            [bowlinggamekata.game :as game]))

;!zprint {:format :skip}
(defn -main [& _]
  (println ((game/roll-many 2 1)
            {})))


(spec-test/instrument)