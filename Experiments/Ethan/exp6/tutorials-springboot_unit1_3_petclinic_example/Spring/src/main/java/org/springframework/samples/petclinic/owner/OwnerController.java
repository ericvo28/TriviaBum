/*
 * Copyright 2002-2013 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.owner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Random;

/**
 * @author Juergen Hoeller
 * @author Ken Krebs
 * @author Arjen Poutsma
 * @author Michael Isvy
 * @Modified By Tanmay Ghosh
 * @Modified By Vivek Bengre
 */
@RestController
class OwnerController {

    @Autowired
    OwnerRepository ownersRepository;

    private final Logger logger = LoggerFactory.getLogger(OwnerController.class);

    //ADDED RequestBody to bring in the new owner from JSON
    @RequestMapping(method = RequestMethod.POST, path = "/owners/new")
    public String saveOwner(@RequestBody Owners owner) {
        ownersRepository.save(owner);
        return "New Owner "+ owner.getFirstName() + " Saved";
    }
     // function just to create dummy data
    @RequestMapping(method = RequestMethod.GET, path = "/owner/create")
    public String createDummyData() {
        Owners o1 = new Owners(1, "John", "Doe", "404 Not found", "some numbers");
        Owners o2 = new Owners(2, "Jane", "Doe", "Its a secret", "you wish");
        Owners o3 = new Owners(3, "Some", "Pleb", "Right next to the Library", "515-345-41213");
        Owners o4 = new Owners(4, "Chad", "Champion", "Reddit memes corner", "420-420-4200");
        ownersRepository.save(o1);
        ownersRepository.save(o2);
        ownersRepository.save(o3);
        ownersRepository.save(o4);
        return "Successfully created dummy data";
    }

    @RequestMapping(method = RequestMethod.GET, path = "/owners")
    public List<Owners> getAllOwners() {
        logger.info("Entered into Controller Layer");
        List<Owners> results = ownersRepository.findAll();
        logger.info("Number of Records Fetched:" + results.size());
        return results;
    }

    @RequestMapping(method = RequestMethod.GET, path = "/owners/{ownerId}")
    public Optional<Owners> findOwnerById(@PathVariable("ownerId") int id) {
        logger.info("Entered into Controller Layer");
        Optional<Owners> results = ownersRepository.findById(id);
        return results;
    }

    //creates a new owner with random attributes of a specific seed
    @RequestMapping(method = RequestMethod.POST, path = "/random")
    public Owners createRandomOwner(@RequestBody int randNum){
        Random rand = new Random(randNum);
        String[] firstNames = {"Alice", "Bob", "Charlie", "David", "Emily", "Frank", "Grace", "Henry", "Isabella", "Jack", "Kate", "Liam", "Mia", "Noah", "Olivia", "Penelope", "Quinn", "Ryan", "Sophia", "Tyler", "Ulysses", "Victoria", "Wyatt", "Xander", "Yasmine", "Zachary", "Ava", "Benjamin", "Chloe", "Daniel", "Ella", "Finn", "Gabriella", "Hayden", "Ivy", "Jacob", "Kennedy", "Lucas", "Lily", "Mason", "Natalie", "Oliver", "Peyton", "Quentin", "Riley", "Stella", "Thomas", "Umi", "Violet", "William"};
        String[] lastNames = {"Smith", "Johnson", "Williams", "Jones", "Brown", "Davis", "Miller", "Wilson", "Moore", "Taylor", "Anderson", "Thomas", "Jackson", "White", "Harris", "Martin", "Thompson", "Garcia", "Martinez", "Robinson", "Clark", "Lewis", "Lee", "Walker", "Hall", "Allen", "Young", "Hernandez", "King", "Wright", "Lopez", "Hill", "Scott", "Green", "Adams", "Baker", "Gonzalez", "Nelson", "Carter", "Mitchell", "Perez", "Roberts", "Turner", "Phillips", "Campbell", "Parker", "Evans", "Edwards", "Collins", "Stewart"};
        String[] streetNames = {"Maple Street", "Oak Avenue", "Cedar Lane", "Pine Road", "Elm Boulevard", "Birch Drive", "Hickory Court", "Willow Way", "Sycamore Circle", "Ash Lane", "Magnolia Street", "Cypress Avenue", "Poplar Lane", "Chestnut Road", "Spruce Boulevard", "Juniper Drive", "Redwood Court", "Cottonwood Way", "Mulberry Circle", "Walnut Lane", "Cherry Street", "Hazel Avenue", "Alder Lane", "Beech Road", "Linden Boulevard", "Fir Drive", "Dogwood Way", "Sassafras Circle", "Locust Street", "Rowan Avenue", "Pecan Lane", "Catalpa Boulevard", "Ginkgo Drive", "Palm Court", "Camphor Way", "Larch Circle", "Bamboo Street", "Palm Avenue", "Cactus Lane", "Bougainvillea Road", "Aloe Boulevard", "Sunflower Drive", "Rose Circle", "Lily Street", "Tulip Avenue", "Daisy Lane", "Lilac Boulevard", "Carnation Drive", "Azalea Court", "Ivy Way", "Fuchsia Circle"};

        Owners randomOwner = new Owners(rand.nextInt(10000),firstNames[rand.nextInt(50)] , lastNames[rand.nextInt(50)], (rand.nextInt(9000) + 100) +" " + streetNames[rand.nextInt(50)], rand.nextInt(1000) + "-" + (rand.nextInt(9000) + 1000));
        ownersRepository.save(randomOwner);
        return randomOwner;
    }

}
