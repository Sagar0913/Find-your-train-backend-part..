package com.Shagun.Train.Repositry;

import com.Shagun.Train.Entity.Train;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface TrainRepository extends JpaRepository<Train,Long> {



}
