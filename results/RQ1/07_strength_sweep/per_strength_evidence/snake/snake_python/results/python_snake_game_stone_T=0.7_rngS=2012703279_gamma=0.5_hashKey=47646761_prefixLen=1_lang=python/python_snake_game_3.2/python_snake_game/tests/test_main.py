"""
Automated test suite for the Python Snake Game.

This module contains tests for the core game functionality,
focusing on runtime wiring and basic core rules.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert isinstance(game, Game)
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake()
    
    assert snake is not None
    assert isinstance(snake, Snake)
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    assert snake._direction == "RIGHT"
    assert snake._growth_pending == 0


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food()
    
    assert food is not None
    assert isinstance(food, Food)
    assert hasattr(food, '_position')
    assert hasattr(food, '_board_width')
    assert hasattr(food, '_board_height')


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision()
    
    assert collision is not None
    assert isinstance(collision, Collision)
    assert hasattr(collision, '_board_width')
    assert hasattr(collision, '_board_height')


def test_snake_movement():
    """Test that the snake moves correctly in different directions."""
    snake = Snake((100, 100))
    
    # Test moving right
    snake.change_direction("RIGHT")
    snake.move()
    assert snake.head == (110, 100)
    
    # Test moving down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.head == (110, 110)
    
    # Test moving left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (100, 110)
    
    # Test moving up
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (100, 100)


def test_snake_growing():
    """Test that the snake grows when instructed."""
    snake = Snake((100, 100))
    
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    snake.move()
    
    # Length should increase by 1
    assert len(snake.segments) == initial_length + 1
    assert snake._growth_pending == 0


def test_food_generation():
    """Test that food generates at valid positions."""
    food = Food(800, 600)
    
    # Store original position
    original_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should change
    assert food.position != original_position
    
    # Position should be within board bounds (assuming 10x10 grid cells)
    x, y = food.position
    assert 0 <= x <= 790  # 800 - 10
    assert 0 <= y <= 590  # 600 - 10


def test_boundary_collision():
    """Test boundary collision detection."""
    collision = Collision(800, 600)
    snake = Snake((800, 300))  # At right boundary
    
    # Should detect collision when snake head is outside boundaries
    assert collision.check_boundary_collision(snake) == True
    
    # Place snake inside boundaries
    snake = Snake((400, 300))  # Inside the board
    assert collision.check_boundary_collision(snake) == False


def test_self_collision():
    """Test self collision detection."""
    collision = Collision(800, 600)
    
    # Create a snake that will collide with itself
    snake = Snake((100, 100))
    snake.change_direction("RIGHT")
    snake.move()  # Head moves to (110, 100)
    snake.change_direction("DOWN")
    snake.move()  # Head moves to (110, 110)
    snake.change_direction("LEFT")
    snake.move()  # Head moves to (100, 110)
    
    # This creates a situation where head would collide with segment at (110, 100)
    # We need to create actual self-collision scenario
    snake = Snake((100, 100))
    snake.change_direction("RIGHT")
    snake.move()
    snake.change_direction("DOWN")
    snake.move()
    
    # Manually insert a segment that will cause self-collision
    snake._segments.append((110, 100))
    snake._segments.append((100, 100))  # This will make head collide with segment at (100, 100)
    
    assert collision.check_self_collision(snake) == True
    
    # Create snake without self collision
    snake2 = Snake((100, 100))
    snake2.change_direction("RIGHT")
    snake2.move()
    
    assert collision.check_self_collision(snake2) == False


def test_food_collision():
    """Test food collision detection."""
    collision = Collision(800, 600)
    snake = Snake((100, 100))
    food = Food(800, 600)
    
    # Place food at snake head position
    food._position = (100, 100)
    
    # Should detect collision
    assert collision.check_food_collision(snake, food) == True
    
    # Place food elsewhere
    food._position = (200, 200)
    
    # Should not detect collision
    assert collision.check_food_collision(snake, food) == False


def test_game_integration():
    """Test basic integration between game components."""
    game = Game(800, 600)
    
    # Verify components are properly instantiated
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify game properties
    assert game._board_width == 800
    assert game._board_height == 600
    assert game._game_running == False