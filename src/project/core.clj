(ns project.core
  (:gen-class))

(defn -main
  "I don't do a whole lot ... yet."
  [& args]
  (println "Hello, World!"))

  (defn create-movie
    [id title director release-year genres]
    {:id id
     :title title
     :director director
     :release-year release-year
     :genres genres})

   (defn create-log
     [log-id movie-id user-id rating review watched-date]
     {:id log-id
      :movie-id movie-id
      :user-id user-id
      :rating rating
      :review review
      :watched-date watched-date})

   (defn average-rating
     [logs]
     (if (empty? logs)
       0.0
       (double (/ (reduce + (map :rating logs))
                  (count logs)))))

(defn highly-rated?
  [{:keys [rating]}]
  (if (>= rating 4.0)
    true
    false))


  (defn has-genre?
    [movie genre]
    (boolean (some #(= genre %) (:genres movie))))

    (defn filter-by-genre
      [movies genre]
      (filter #(has-genre? % genre) movies))

    (defn user-logs
      [logs user-id]
      (filter #(= (:user-id %) user-id) logs))

    (defn movie-average-rating
      [logs movie-id]
      (->> logs
           (filter #(= (:movie-id %) movie-id))
           average-rating))

    (defn top-rated-movies
      [movies logs n]
      (->> movies
           (sort-by #(movie-average-rating logs (:id %)))
           reverse
           (take n)))

    (defn movie-stats
      [movie logs]
      (let [m-logs (filter #(= (:movie-id %) (:id movie)) logs)]
        (assoc movie
               :log-count (count m-logs)
               :average-rating (average-rating m-logs))))

    (defn group-movies-by-year
      [movies]
      (group-by :release-year movies))

    (defn user-favorite-genre
      [logs movies user-id]
      (let [u-logs (user-logs logs user-id)
            high-rated-ids (set (map :movie-id (filter highly-rated? u-logs)))
            genres (->> movies
                        (filter #(contains? high-rated-ids (:id %)))
                        (mapcat :genres))]
        (if (seq genres)
          (first (apply max-key val (frequencies genres)))
          nil)))

    (defn recent-reviews
      [logs n]
      (->> logs
           (sort-by :watched-date)
           reverse
           (take n)))
