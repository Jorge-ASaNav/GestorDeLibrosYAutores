package com.libreria.GestorDeLibros.controlador;

import com.libreria.GestorDeLibros.modelo.Autor;
import com.libreria.GestorDeLibros.servicio.IAutorServicio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.platform.engine.TestExecutionResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(AutorControlador.class)
class AutorControladorTest {

    @Autowired
    private MockMvc mockMvc;


    @MockitoBean
    private IAutorServicio autorServicio;

    @BeforeEach
    void setUp() {
    }

    @Test
    void listadoDeAutores() throws Exception{
        Autor autor1=new Autor(1,"jorge","jorge@gmail.com", LocalDate.of(1998,5,8));
        Autor autor2=new Autor(2,"cesar","cesar@gmail.com", LocalDate.of(1998,11,23));
        List<Autor> listaAutores=List.of(autor1,autor2);
        when(autorServicio.listarAutores()).thenReturn(listaAutores);
        mockMvc.perform(get("/api-libros/v1/autor")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].nombre").value("jorge"))
                .andExpect(jsonPath("$[1].email").value("cesar@gmail.com"));

    }

    @Test
    void buscarAutorPorId() throws Exception{
        Autor autor1=new Autor(1,"jorge","jorge@gmail.com", LocalDate.of(1998,5,8));
        when(autorServicio.buscarAutorPorId(1)).thenReturn(Optional.of(autor1));

        mockMvc.perform(get("/api-libros/v1/autor/1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void buscarAutorPorNombre() throws Exception{
        Autor autor1=new Autor(1,"jorge","jorge@gmail.com", LocalDate.of(1998,5,8));
        List<Autor> listaAutores=List.of(autor1);
        when(autorServicio.buscarPorNombre("jorge")).thenReturn(listaAutores);

        mockMvc.perform(get("/api-libros/v1/autor/buscar")
                        .param("nombre","jorge").accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk());

    }

    @Test
    void agregarAutor() throws Exception {
        Autor agregado=new Autor(1,"jorge","jorge@gmail.com", LocalDate.of(1998,5,8));
        when(autorServicio.agregarAutor(any(Autor.class))).thenReturn(agregado);

        mockMvc.perform(post("/api-libros/v1/autor")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "nombre":"jorge",
                            "email":"jorge@gmail.com",
                            "fechaNacimiento":"1998-05-08"
                        }
                        """)).andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("jorge"))
                .andExpect(jsonPath("$.email").value("jorge@gmail.com"));
    }

    @Test
    void actualizarAutor() throws Exception{
        Autor autor=new Autor(1,"jorge","jorge@gmail.com", LocalDate.of(1998,5,8));
        Autor actualizado=new Autor(1,"jorge","jorge1@gmail.com", LocalDate.of(1998,5,8));
        when(autorServicio.actualizarAutor(anyInt(),any(Autor.class))).thenReturn(actualizado);

        mockMvc.perform(put("/api-libros/v1/autor/1")
                .contentType(MediaType.APPLICATION_JSON)

                .content("""
                         {
                            "nombre":"jorge",
                            "email":"jorge1@gmail.com",
                            "fechaNacimiento":"1998-05-08"
                        }
                        """)).andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("jorge"))
                .andExpect(jsonPath("$.email").value("jorge1@gmail.com"));
    }

    @Test
    void borrarAutor() throws Exception{
        doNothing().when(autorServicio).borrarAutorPorId(1);
        autorServicio.borrarAutorPorId(1);
        mockMvc.perform(delete("/api-libros/v1/autor/1")).andExpect(status().isNotFound());
    }
}