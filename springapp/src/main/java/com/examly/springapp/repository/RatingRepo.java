package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.*;

@Repository
public interface RatingRepo extends JpaRepository<Rating, Integer> {}
