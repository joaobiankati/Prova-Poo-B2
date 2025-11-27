package br.cesul.spacecargo.repository;

import br.cesul.spacecargo.config.MongoConfig;
import br.cesul.spacecargo.model.CargoModel;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Updates.set;

//Classe pronta, nao precisa mexer
public class CargoRepository {

    private final MongoCollection<CargoModel> col;

    public CargoRepository(MongoDatabase db) {
        this(db, "cargos");
    }

    public CargoRepository(MongoDatabase db, String collectionName) {
        this.col = db.getCollection(collectionName, CargoModel.class);
    }

    public List<CargoModel> findAll() {
        var list = new ArrayList<CargoModel>();
        col.find().into(list);
        return list;
    }

    public void save(CargoModel c) {
        col.insertOne(c);
    }

    private Bson byId(String id) {
        return Filters.or(Filters.eq("_id", id), Filters.eq("id", id));
    }

    public void toggleFragile(String id) {
        var found = col.find(byId(id)).first();
        if (found != null) {
            col.updateOne(byId(id), set("fragile", !found.isFragile()));
        }
    }

    public void updateWeight(String id, double newWeight) {
        col.updateOne(byId(id), set("weight", newWeight));
    }

    public void deleteAll() {
        col.deleteMany(new Document());
    }
}