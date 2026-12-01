(ns project.core-test
  (:require [midje.sweet :refer :all]
            [project.core :refer :all]))

    (fact
      (create-movie 1 "Inception" "Christopher Nolan" 2010 ["Sci-Fi" "Thriller"])
      => {:id 1
          :title "Inception"
          :director "Christopher Nolan"
          :release-year 2010
          :genres ["Sci-Fi" "Thriller"]})

    (fact
      (create-movie 2 "Titanic" "James Cameron" 1997 [])
      => {:id 2
          :title "Titanic"
          :director "James Cameron"
          :release-year 1997
          :genres []})


    (fact
      (create-log 1 10 5 5 "Odlican film!" "2026-10-01")
      => {:id 1
          :movie-id 10
          :user-id 5
          :rating 5
          :review "Odlican film!"
          :watched-date "2026-10-01"})

    (fact
      (create-log 2 11 6 4 nil "2026-10-02")
      => {:id 2
          :movie-id 11
          :user-id 6
          :rating 4
          :review nil
          :watched-date "2026-10-02"})


    (fact
      (average-rating [{:rating 4} {:rating 5} {:rating 3}])
      => 4.0)

    (fact
      (average-rating [{:rating 5} {:rating 5} {:rating 5}])
      => 5.0)

    (fact
      (average-rating [{:rating 4}])
      => 4.0)

    (fact
      (average-rating [])
      => 0.0)


    (fact
      (highly-rated? {:rating 4.5})
      => true)

    (fact
      (highly-rated? {:rating 4.0})
      => true)

    (fact
      (highly-rated? {:rating 3.5})
      => false)

    (fact
      (highly-rated? {:rating 2.0})
      => false)

    (fact
      (has-genre? {:genres ["Sci-Fi" "Action"]} "Sci-Fi")
      => true

      (has-genre? {:genres ["Sci-Fi" "Action"]} "Comedy")
      => false

      (has-genre? {:genres []} "Drama")
      => false)

    (fact
      (filter-by-genre [{:id 1 :genres ["Sci-Fi" "Action"]}
                        {:id 2 :genres ["Drama"]}
                        {:id 3 :genres ["Sci-Fi"]}]
                       "Sci-Fi")
      => [{:id 1 :genres ["Sci-Fi" "Action"]}
          {:id 3 :genres ["Sci-Fi"]}]

      (filter-by-genre [{:id 1 :genres ["Drama"]}] "Comedy")
      => []

      (filter-by-genre [] "Sci-Fi")
      => [])

    (fact
      (user-logs [{:id 1 :user-id 5 :rating 4}
                  {:id 2 :user-id 6 :rating 5}
                  {:id 3 :user-id 5 :rating 3}]
                 5)
      => [{:id 1 :user-id 5 :rating 4}
          {:id 3 :user-id 5 :rating 3}]

      (user-logs [{:id 1 :user-id 6 :rating 5}] 5)
      => []

      (user-logs [] 5)
      => [])

      (fact
        (movie-average-rating [{:movie-id 1 :rating 5}
                               {:movie-id 1 :rating 3}
                               {:movie-id 2 :rating 4}] 1)
        => 4.0

        (movie-average-rating [{:movie-id 2 :rating 4}] 1)
        => 0.0)

      (fact
        (let [m1 {:id 1 :title "Inception"}
              m2 {:id 2 :title "Titanic"}
              m3 {:id 3 :title "Avatar"}
              logs [{:movie-id 1 :rating 5}
                    {:movie-id 2 :rating 2}
                    {:movie-id 3 :rating 4}]]
          (top-rated-movies [m1 m2 m3] logs 2)
          => [m1 m3]))

      (fact
        (let [movie {:id 1 :title "Inception"}
              logs [{:movie-id 1 :rating 5} {:movie-id 1 :rating 3}]]
          (movie-stats movie logs)
          => {:id 1 :title "Inception" :log-count 2 :average-rating 4.0}))

      (fact
        (let [m1 {:id 1 :release-year 2010}
              m2 {:id 2 :release-year 2010}
              m3 {:id 3 :release-year 1997}]
          (group-movies-by-year [m1 m2 m3])
          => {2010 [m1 m2]
              1997 [m3]}))

      (fact
        (let [m1 {:id 1 :genres ["Sci-Fi" "Action"]}
              m2 {:id 2 :genres ["Sci-Fi" "Drama"]}
              m3 {:id 3 :genres ["Romance"]}
              logs [{:user-id 10 :movie-id 1 :rating 5.0}
                    {:user-id 10 :movie-id 2 :rating 4.5}
                    {:user-id 10 :movie-id 3 :rating 2.0}]]
          (user-favorite-genre logs [m1 m2 m3] 10)
          => "Sci-Fi"))

      (fact
        (let [l1 {:id 1 :watched-date "2026-10-01"}
              l2 {:id 2 :watched-date "2026-11-15"}
              l3 {:id 3 :watched-date "2026-10-20"}]
          (recent-reviews [l1 l2 l3] 2)
          => [l2 l3]))