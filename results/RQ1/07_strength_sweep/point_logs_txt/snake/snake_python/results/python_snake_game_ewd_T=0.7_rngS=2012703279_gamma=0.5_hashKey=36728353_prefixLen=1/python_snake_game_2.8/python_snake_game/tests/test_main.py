"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the main game components can be imported and instantiated.
    
    This ensures the basic runtime wiring works as expected.
    """
    # Test that we can import and create instances of all core classes
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that the instances were created successfully
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None


def test_snake_movement() -> None:
    """
    Test basic snake movement functionality.
    
    This tests one small core rule: snake movement logic.
    """
    # Create a snake at initial position
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.get_head() == initial_position
    assert snake.get_length() == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement occurred correctly
    expected_head = (110, 100)  # Moving right by 10 units
    assert snake.get_head() == expected_head
    assert snake.get_length() == 1


def test_food_generation() -> None:
    """
    Test food generation functionality.
    
    This tests one small core rule: food positioning logic.
    """
    # Create food with specific grid size
    grid_size = (20, 20)
    food = Food(grid_size)
    
    # Verify initial food position is within grid bounds
    food_position = food.get_position()
    assert 0 <= food_position[0] < grid_size[0]
    assert 0 <= food_position[1] < grid_size[1]


def test_collision_detection() -> None:
    """
    Test basic collision detection functionality.
    
    This tests one small core rule: collision checking logic.
    """
    # Create test data
    snake_head = (50, 50)
    snake_body = [(40, 50), (30, 50), (20, 50)]
    food_position = (100, 100)
    screen_size = (800, 600)
    
    # Test collision detection
    collision_result = Collision.check_collision(
        snake_head, snake_body, food_position, screen_size
    )
    
    # Verify collision results
    assert collision_result['head_hit_body'] is False  # Head doesn't hit body
    assert collision_result['head_hit_wall'] is False  # Head doesn't hit wall
    assert collision_result['ate_food'] is False  # Head doesn't eat food
    
    # Test with head hitting body
    collision_result_with_body_collision = Collision.check_collision(
        snake_body[0], snake_body, food_position, screen_size
    )
    
    assert collision_result_with_body_collision['head_hit_body'] is True


def test_snake_growth() -> None:
    """
    Test snake growth functionality.
    
    This tests one small core rule: snake growth logic.
    """
    # Create a snake
    snake = Snake()
    
    # Verify initial state
    assert snake.get_length() == 1
    
    # Grow the snake
    snake.grow()
    
    # Move to trigger growth
    snake.move()
    
    # Verify growth occurred
    assert snake.get_length() == 2


def test_food_avoidance() -> None:
    """
    Test that food generation avoids snake body positions.
    
    This tests one small core rule: food placement logic.
    """
    # Create a snake and move it
    snake = Snake()
    snake.move()  # Move once to get a body segment
    
    # Create food and generate it away from snake
    food = Food()
    food.generate_food(snake.get_body())
    
    # Verify food position is not on snake body
    food_position = food.get_position()
    snake_body = snake.get_body()
    
    assert food_position not in snake_body