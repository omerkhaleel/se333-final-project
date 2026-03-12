/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class OwnerCustomTest {

	@Test
	void testAddPetAndGetPetByNameAndId() {
		Owner owner = new Owner();
		owner.setFirstName("Jane");
		owner.setLastName("Doe");
		owner.setAddress("123 Test Ave");
		owner.setCity("TestCity");
		owner.setTelephone("1234567890");

		Pet pet = new Pet();
		pet.setName("Whiskers");
		pet.setBirthDate(LocalDate.of(2020, 1, 1));

		PetType type = new PetType();
		type.setName("cat");
		pet.setType(type);

		assertThat(owner.getPets()).isEmpty();

		owner.addPet(pet);

		assertThat(owner.getPets()).hasSize(1);
		assertThat(owner.getPet("Whiskers")).isSameAs(pet);
		assertThat(owner.getPet("whiskers")).isSameAs(pet);
		assertThat(owner.getPet("WHISKERS")).isSameAs(pet);
		assertThat(owner.getPet("NotPresent")).isNull();

		pet.setId(123);
		assertThat(owner.getPet(123)).isSameAs(pet);
		assertThat(owner.getPet(321)).isNull();
	}

}
