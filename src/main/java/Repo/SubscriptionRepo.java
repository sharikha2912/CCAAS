package Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.Subscription;

@Repository
public interface SubscriptionRepo extends JpaRepository<Subscription,Long> {

}
