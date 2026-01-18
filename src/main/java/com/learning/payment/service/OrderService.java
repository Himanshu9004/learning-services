package com.learning.payment.service;

import com.learning.common.utility.NonNullBeanUtil;
import com.learning.payment.dto.OrderDto;
import com.learning.payment.entity.OrderEntity;
import com.learning.payment.repository.OrderRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository itemRepository;

    public OrderService(OrderRepository orderRepository, OrderItemRepository itemRepository) {
        this.orderRepository = orderRepository; this.itemRepository = itemRepository;
    }

    public OrderDto createOrUpdate(OrderDto dto) {
        if (dto.getUserId() == null || dto.getLearnerId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId and learnerId required");
        }
        OrderEntity entity = null;
        if (dto.getId() != null) {
            entity = orderRepository.findById(dto.getId()).orElse(null);
        }
        if (entity == null) {
            entity = new OrderEntity();
            NonNullBeanUtil.copyNonNull(dtoToEntity(dto), entity);
            entity.setCreatedAt(LocalDateTime.now());
            orderRepository.save(entity);
        } else {
            OrderEntity update = dtoToEntity(dto);
            NonNullBeanUtil.copyNonNull(update, entity);
            entity.setUpdatedAt(LocalDateTime.now());
            orderRepository.save(entity);
        }

        return entityToDto(entity);
    }

    public OrderDto getById(Integer id) {
        OrderEntity e = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "order not found"));
        return entityToDto(e);
    }

    public List<OrderDto> listAll() {
        return orderRepository.findAll().stream().map(this::entityToDto).collect(Collectors.toList());
    }

    public void deleteById(Integer id) {
        if (!orderRepository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "order not found");
        orderRepository.deleteById(id);
    }

    private OrderEntity dtoToEntity(OrderDto d) {
        OrderEntity e = new OrderEntity();
        BeanUtils.copyProperties(d, e);
        return e;
    }

    private OrderDto entityToDto(OrderEntity e) {
        OrderDto d = new OrderDto();
        BeanUtils.copyProperties(e, d);
        return d;
    }
}

