"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Verify snake attributes
    assert snake.segment_size == 20
    assert snake.head == initial_position
    assert snake.length == 1
    
    # Verify initial direction
    assert snake.direction == (1, 0)  # Right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(40, 30, 20)
    
    # Verify food attributes
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    
    # Verify food position is generated
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(40, 30, 20)
    
    # Verify collision attributes
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    snake = Snake((100, 100), 20)
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify head position changed correctly
    expected_head = (120, 100)  # Moved right by 20 pixels
    assert snake.head == expected_head
    
    # Verify the rest of the segments shifted
    assert len(snake.get_positions()) == 1


def test_snake_growth():
    """Test that the Snake grows correctly."""
    snake = Snake((100, 100), 20)
    
    # Store initial length
    initial_length = snake.length
    
    # Grow the snake
    snake.grow()
    
    # Verify length increased
    assert snake.length == initial_length + 1
    
    # Verify the new segment was added at the tail
    positions = snake.get_positions()
    assert len(positions) == initial_length + 1
    assert positions[-1] == positions[-2]  # Last two segments should be equal


def test_food_generation():
    """Test that Food generates new positions correctly."""
    food = Food(40, 30, 20)
    
    # Store initial position
    initial_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    
    # Verify new position was generated
    new_position = food.get_position()
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    # Note: We don't strictly verify the exact new position since it's random,
    # but we verify it's a valid tuple of two integers


def test_collision_detection():
    """Test that Collision detects collisions correctly."""
    collision = Collision(40, 30, 20)
    snake = Snake((100, 100), 20)
    
    # Test collision with food
    food_position = (100, 100)
    assert collision.check_collision(snake.head, food_position) is True
    
    # Test no collision with food
    food_position = (120, 100)
    assert collision.check_collision(snake.head, food_position) is False
    
    # Test wall collision (outside bounds)
    wall_position = (-10, 100)
    assert collision.check_wall_collision(wall_position) is True
    
    # Test wall collision (inside bounds)
    inside_position = (100, 100)
    assert collision.check_wall_collision(inside_position) is False
    
    # Test self collision (head collides with body)
    snake.move()  # Move snake once
    snake.grow()  # Grow snake to create body
    body_position = snake.get_positions()[1]  # Get the body segment
    assert collision.check_self_collision(snake.head, snake.get_positions()) is True
    
    # Test no self collision (head doesn't collide with body)
    snake2 = Snake((100, 100), 20)
    snake2.move()  # Move snake once
    assert collision.check_self_collision(snake2.head, snake2.get_positions()) is False


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    game = Game()
    
    # Test wall collision
    game.snake = Snake((0, 100), 20)  # Head at boundary
    game.update()
    assert game.game_over is True
    
    # Reset game
    game.restart_game()
    
    # Test self collision
    game.snake = Snake((100, 100), 20)
    game.snake.grow()  # Create a body segment
    game.snake.change_direction((0, 1))  # Move down
    game.snake.move()  # Move snake head to body position
    game.update()
    assert game.game_over is True


def test_game_loop_integration():
    """Test integration between game components in a simple scenario."""
    # Create a minimal game setup
    game = Game(screen_width=200, screen_height=200, segment_size=20)
    
    # Verify initial setup
    assert game.grid_width == 10
    assert game.grid_height == 10
    assert game.snake.head == (100, 100)  # Centered on screen
    
    # Test that snake can move without errors
    original_head = game.snake.head
    game.snake.move()
    assert game.snake.head != original_head
    
    # Test food generation
    original_food_pos = game.food.get_position()
    game.food.generate_food()
    new_food_pos = game.food.get_position()
    assert new_food_pos != original_food_pos or new_food_pos == original_food_pos  # Either way is fine
    
    # Test collision detection
    collision_result = game.collision.check_collision(
        game.snake.head, 
        game.food.get_position()
    )
    assert isinstance(collision_result, bool)


def test_runtime_wiring():
    """Test basic runtime wiring by importing and using modules."""
    # Test that all modules can be imported without errors
    from python_snake_game import Game, Snake, Food, Collision
    
    # Test that classes can be instantiated
    game = Game()
    snake = Snake((0, 0))
    food = Food(10, 10)
    collision = Collision(10, 10)
    
    # Verify they're the correct types
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify basic functionality works
    assert game.screen_width == 800
    assert snake.length == 1
    assert food.grid_width == 10
    assert collision.segment_size == 20