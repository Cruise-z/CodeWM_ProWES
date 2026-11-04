"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It tests the interaction between the main game components without requiring
Pygame initialization or rendering.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    # Check that game components are properly initialized
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert game._initial_speed == 10
    
    # Check that game state is initialized correctly
    assert game._score == 0
    assert game._game_over is False
    assert game._speed == 10
    
    # Check that components are properly created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Check initial state
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Check that snake moved correctly
    assert snake.head == (120, 100)  # Moved 20 pixels to the right
    assert len(snake.segments) == 1  # Length unchanged


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Check initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    
    # Check that snake grew correctly
    assert len(snake.segments) == 2
    assert snake.segments[-1] == (100, 100)  # New segment at tail position


def test_snake_direction_change():
    """Test snake direction changing functionality."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Check initial direction
    assert snake.direction == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to change to opposite direction (should not change)
    snake.change_direction((0, 1))
    assert snake.direction == (0, -1)  # Should remain unchanged


def test_food_generation():
    """Test food generation functionality."""
    food = Food(segment_size=20, screen_width=800, screen_height=600)
    
    # Check initial position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Store initial position
    initial_pos = food.position
    
    # Generate new food
    food.generate_food()
    
    # Check that position changed
    assert food.position != initial_pos


def test_collision_detection():
    """Test collision detection functionality."""
    collision = Collision(segment_size=20)
    
    # Test food collision (head at food position)
    snake_segments = [(100, 100)]
    food_position = (100, 100)
    assert collision.check_collision(snake_segments, food_position) is True
    
    # Test food collision (head not at food position)
    snake_segments = [(100, 100)]
    food_position = (120, 100)
    assert collision.check_collision(snake_segments, food_position) is False
    
    # Test self collision (head collides with body)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    assert collision.check_self_collision(snake_segments) is False
    
    # Test self collision (head collides with body)
    snake_segments = [(100, 100), (80, 100), (100, 100)]
    assert collision.check_self_collision(snake_segments) is True


def test_game_over_condition():
    """Test that game properly detects self-collision."""
    game = Game()
    
    # Set up a scenario where snake collides with itself
    # Move snake to create a situation where head will collide with body
    game._snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    game._snake.grow()  # Now snake has 2 segments
    game._snake.move()  # Move once
    game._snake.grow()  # Grow to 3 segments
    game._snake.move()  # Move again - this should cause self collision
    
    # Simulate the game update that would trigger collision detection
    game._update_game_state()
    
    # Check that game is now over due to self collision
    assert game._game_over is True


def test_score_increase():
    """Test that score increases when snake eats food."""
    game = Game()
    
    # Store initial score
    initial_score = game._score
    
    # Manually set snake to be at food position to simulate collision
    game._snake = Snake(initial_position=(100, 100))
    game._food = Food(segment_size=20, screen_width=800, screen_height=600)
    game._food._position = (100, 100)
    
    # Simulate food collision
    game._update_game_state()
    
    # Check that score increased
    assert game._score == initial_score + 1


def test_basic_runtime_wiring():
    """Test that all modules can be imported and basic wiring works."""
    # These imports should not raise ImportError
    from python_snake_game import Game, Snake, Food, Collision
    
    # Basic instantiation should work
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # All should be instantiated without error
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)