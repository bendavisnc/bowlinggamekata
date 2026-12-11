find . -iname '*.clj' -o -iname '*.java' | entr sh -c "./scripts/format.sh ; ./scripts/test.sh"
