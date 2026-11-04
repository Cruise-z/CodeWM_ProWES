"""
Automated tests for the Python Snake Game.

This module contains tests for the core game functionality,
focusing on runtime wiring and basic game rules.
"""

import pytest
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert isinstance(game, Game)
    assert game._grid_width == 20
    assert game._grid_height == 20
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over is False
    assert game._score == 0


def test_game_reset():
    """Test that the game resets properly."""
    game = Game()
    
    # Modify game state
    game._score = 10
    game._game_over = True
    game._snake = Snake((5, 5))
    
    # Reset the game
    game._reset_game()
    
    # Check reset values
    assert game._score == 0
    assert game._game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test that snake movement works correctly."""
    snake = Snake((10, 10))
    
    # Initial position
    assert snake.get_head() == (10, 10)
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.get_head() == (11, 10)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.get_head() == (11, 11)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.get_head() == (10, 11)
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.get_head() == (10, 10)


def test_snake_growth():
    """Test that snake grows when eating food."""
    snake = Snake((10, 10))
    
    # Initial body length
    initial_length = len(snake.get_body())
    assert initial_length == 1
    
    # Grow the snake
    snake.grow()
    
    # Body length should increase
    assert len(snake.get_body()) == 2
    
    # Grow again
    snake.grow()
    
    # Body length should increase again
    assert len(snake.get_body()) == 3


def test_food_generation():
    """Test that food generates at valid positions."""
    food = Food(20, 20)
    
    # Generate food
    food._generate_food()
    
    # Position should be within grid bounds
    pos = food.get_position()
    assert 0 <= pos[0] < 20
    assert 0 <= pos[1] < 20


def test_food_generation_avoiding_snake():
    """Test that food doesn't generate on snake body."""
    snake = Snake((10, 10))
    snake.grow()  # Make snake longer
    
    food = Food(20, 20)
    
    # Generate food while avoiding snake body
    food.generate_food(snake.get_body())
    
    # Food position should not be on snake body
    assert food.get_position() not in snake.get_body()


def test_wall_collision_detection():
    """Test wall collision detection."""
    collision = Collision(20, 20)
    
    # Test inside bounds - should not collide
    assert collision.check_wall_collision((10, 10)) is False
    
    # Test collision with left wall
    assert collision.check_wall_collision((-1, 10)) is True
    
    # Test collision with right wall
    assert collision.check_wall_collision((20, 10)) is True
    
    # Test collision with top wall
    assert collision.check_wall_collision((10, -1)) is True
    
    # Test collision with bottom wall
    assert collision.check_wall_collision((10, 20)) is True


def test_self_collision_detection():
    """Test self collision detection."""
    snake = Snake((10, 10))
    
    # No self collision initially
    assert snake.check_self_collision() is False
    
    # Create a self collision scenario
    snake.grow()
    snake.change_direction((0, 1))
    snake.move()
    
    # Move to create self collision
    snake.change_direction((1, 0))
    snake.move()
    snake.change_direction((0, -1))
    snake.move()
    
    # Should detect self collision
    assert snake.check_self_collision() is True


def test_food_collision_detection():
    """Test food collision detection."""
    snake = Snake((10, 10))
    food = Food(20, 20)
    collision = Collision(20, 20)
    
    # Place food at snake head position
    food._position = (10, 10)
    
    # Should detect collision
    assert collision.check_food_collision(snake, food) is True
    
    # Place food elsewhere
    food._position = (15, 15)
    
    # Should not detect collision
    assert collision.check_food_collision(snake, food) is False


def test_game_step_simulation():
    """Test a simulated game step."""
    game = Game()
    
    # Store initial state
    initial_score = game.get_score()
    initial_game_over = game.is_game_over()
    
    # Simulate a game step
    game._simulate_game_step()
    
    # Score should remain the same (no food eaten)
    assert game.get_score() == initial_score
    # Game should not be over (no collisions)
    assert game.is_game_over() == initial_game_over


def test_game_state_retrieval():
    """Test retrieving the current game state."""
    game = Game()
    
    state = game.get_game_state()
    
    assert "snake_body" in state
    assert "food_position" in state
    assert "game_over" in state
    assert "score" in state
    
    # Check initial values
    assert len(state["snake_body"]) == 1
    assert state["game_over"] is False
    assert state["score"] == 0


def test_direction_change_prevents_180():
    """Test that snake cannot reverse 180 degrees."""
    snake = Snake((10, 10))
    
    # Initial direction is right (1, 0)
    assert snake._direction == (1, 0)
    
    # Try to go left (opposite direction)
    snake.change_direction((-1, 0))
    
    # Direction should remain unchanged
    assert snake._direction == (1, 0)
    
    # Try to go up
    snake.change_direction((0, -1))
    
    # Direction should change
    assert snake._direction == (0, -1)
    
    # Try to go down (opposite of up)
    snake.change_direction((0, 1))
    
    # Direction should change
    assert snake._direction == (0, 1)