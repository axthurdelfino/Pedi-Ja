package application.pedija.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import application.pedija.dto.ResponseProduct;
import application.pedija.entities.Product;
import application.pedija.mappers.ProductMapper;
import application.pedija.repositories.ProductRepository;

public class ProductServiceTest {


  @Mock
  private ProductRepository productRepository;

  @Mock
  private ProductMapper productMapper;

  @Mock
  private StockMovementService stockMovementService;


  @InjectMocks
  private ProductService productService;

  @BeforeEach
  void setup() {
    MockitoAnnotations.openMocks(this);
  }
  @Test
  @DisplayName("Finding all the products")
  void findAllProductsCase1() {
      Product teclado = new Product(
        1L,
        "Teclado",
        "Teclado Gamer",
        BigDecimal.valueOf(10),
        30
    );

    ResponseProduct produto = new ResponseProduct();
    produto.setId(1L);
    produto.setDescricao("Teclado Gamer");
    produto.setEstoque(30);
    produto.setNome("Teclado");
    produto.setPreco (BigDecimal.valueOf(10));


    when(productRepository.findAll()).thenReturn(List.of(teclado));
    when(productMapper.toResponse(teclado)).thenReturn(produto);

    List<ResponseProduct> result = productService.findAll();
    assertNotNull(result);
    assertEquals(1, result.size());
    assertEquals("Teclado", result.get(0).getNome());
    assertEquals(BigDecimal.valueOf(10), result.get(0).getPreco());

    verify(productRepository, times(1)).findAll();
    verify(productMapper, times(1)).toResponse(teclado);

  }
  @Test
  @DisplayName("Nao deve retornar nenhum Produto")
  void NotFindingProducts() {
    when(productRepository.findAll()).thenReturn(List.of());

    List<ResponseProduct> result = productService.findAll();

    assertTrue(result.isEmpty());
    assertNotNull(result);

    verify(productRepository).findAll();
    verifyNoInteractions(productMapper);
  }
}
