package tn.esprit.spring.entities;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Date;
import org.junit.jupiter.api.Test;

class EntitiesTest {

    @Test
    void user() {
        Date d = new Date();
        User u = new User(1L, "Eya", "Test", d, Role.INGENIEUR);
        u.setId(2L);
        u.setFirstName("A");
        u.setLastName("B");
        u.setDateNaissance(d);
        u.setRole(Role.TECHNICIEN);
        assertEquals(2L, u.getId());
        assertEquals("A", u.getFirstName());
        assertEquals("B", u.getLastName());
        assertEquals(d, u.getDateNaissance());
        assertEquals(Role.TECHNICIEN, u.getRole());
        assertTrue(u.toString().contains("A"));
        assertNull(new User().getId());
        assertNull(new User("A", "B", d, Role.INGENIEUR).getId());
    }

    @Test
    void employe() {
        Employe e = new Employe(1L, "p", "n", "e", "x", true, Role.INGENIEUR);
        e.setId(2L);
        e.setPrenom("p2");
        e.setNom("n2");
        e.setEmail("e2");
        e.setPassword("x2");
        e.setActif(false);
        e.setRole(Role.TECHNICIEN);
        e.setDepartements(new ArrayList<>());
        Contrat c = new Contrat();
        e.setContrat(c);
        assertEquals(2L, e.getId());
        assertEquals("p2", e.getPrenom());
        assertEquals("n2", e.getNom());
        assertEquals("e2", e.getEmail());
        assertEquals("x2", e.getPassword());
        assertFalse(e.isActif());
        assertEquals(Role.TECHNICIEN, e.getRole());
        assertTrue(e.getDepartements().isEmpty());
        assertSame(c, e.getContrat());
        assertTrue(e.toString().contains("n2"));
        assertNull(new Employe().getId());
        assertEquals("n", new Employe("n", "p", "e", "x", true, Role.INGENIEUR).getNom());
        assertEquals("n", new Employe("n", "p", "e", true, Role.INGENIEUR).getNom());
    }

    @Test
    void autres() {
        Date d = new Date();
        Contrat c = new Contrat(d, "CDI", 10f);
        Employe e = new Employe();
        c.setReference(1L);
        c.setDateDebut(d);
        c.setTypeContrat("CDD");
        c.setSalaire(20f);
        c.setEmploye(e);
        assertEquals(1L, c.getReference());
        assertEquals(d, c.getDateDebut());
        assertEquals("CDD", c.getTypeContrat());
        assertEquals(20f, c.getSalaire());
        assertSame(e, c.getEmploye());

        Entreprise en = new Entreprise("a", "b");
        en.setId(1L);
        en.setName("c");
        en.setRaisonSocial("r");
        en.setDepartements(new ArrayList<>());
        assertEquals(1L, en.getId());
        assertEquals("c", en.getName());
        assertEquals("r", en.getRaisonSocial());
        assertTrue(en.getDepartements().isEmpty());
        assertNull(new Entreprise().getId());

        Departement dep = new Departement("x");
        dep.setId(1L);
        dep.setName("y");
        dep.setEmployes(new ArrayList<>());
        dep.setEntreprise(en);
        assertEquals(1L, dep.getId());
        assertEquals("y", dep.getName());
        assertTrue(dep.getEmployes().isEmpty());
        assertSame(en, dep.getEntreprise());
        assertNull(new Departement().getId());
    }
}
