"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object can be initialized correctly."""
    game = Game()
    assert game is not None
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake object can be initialized correctly."""
    initial_position = [(10, 10), (9, 10), (8, 10)]
    snake = Snake(initial_position)
    assert snake is not None
    assert snake.segments == initial_position
    assert snake.head == (10, 10)


def test_food_initialization():
    """Test that the Food object can be initialized correctly."""
    food = Food(20, 15)
    assert food is not None
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision object can be initialized correctly."""
    collision = Collision(20, 15)
    assert collision is not None


def test_game_run():
    """Test that the game can run without errors."""
    game = Game()
    result = game.run_game()
    assert result == "success"


def test_snake_movement():
    """Test that the snake can move correctly."""
    initial_position = [(10, 10), (9, 10), (8, 10)]
    snake = Snake(initial_position)
    
    # Store initial head position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved one step to the right (default direction)
    expected_new_head = (original_head[0] + 1, original_head[1])
    assert snake.head == expected_new_head
    
    # Body should follow the head
    assert snake.segments[1] == original_head


def test_snake_growth():
    """Test that the snake can grow correctly."""
    initial_position = [(10, 10), (9, 10), (8, 10)]
    snake = Snake(initial_position)
    
    # Store initial segments count
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Length should increase by one
    assert len(snake.segments) == initial_length + 1
    
    # Tail should be duplicated (since grow adds a segment at the tail)
    assert snake.segments[-1] == snake.segments[-2]


def test_food_generation():
    """Test that food can be generated correctly."""
    game = Game()
    initial_food_pos = game._food.position
    
    # Generate new food (this will overwrite the existing food)
    game._food.generate_food(game._snake.segments)
    
    # New food position should be different from the old one (very likely)
    # We're mainly testing that it doesn't crash
    assert game._food.position is not None


def test_collision_detection():
    """Test basic collision detection functionality."""
    game = Game()
    collision = Collision(game._grid_width, game._grid_height)
    
    # Test wall collision with a position outside the grid
    wall_collision = collision.check_wall_collision((-1, 10))
    assert wall_collision is True
    
    # Test wall collision with a valid position
    valid_collision = collision.check_wall_collision((10, 10))
    assert valid_collision is False
    
    # Test self collision with a snake that doesn't collide with itself
    snake = Snake([(10, 10), (11, 10), (12, 10)])
    self_collision = collision.check_self_collision(snake)
    assert self_collision is False


def test_game_update():
    """Test that the game update logic works correctly."""
    game = Game()
    
    # Initially, game should not be over
    assert game.game_over is False
    
    # Call update once
    game.update()
    
    # After one update, game should still be running
    assert game.game_over is False
    
    # Score should remain zero (no food eaten yet)
    assert game.score == 0


def test_snake_direction_change():
    """Test that snake direction can be changed correctly."""
    snake = Snake([(10, 10), (9, 10), (8, 10)])
    
    # Store initial direction
    original_direction = snake._direction
    
    # Try to change direction to up
    snake.change_direction((0, -1))
    
    # Direction should be updated
    assert snake._direction == (0, -1)
    
    # Try to prevent 180-degree turn (should not change direction)
    snake.change_direction((0, 1))  # Trying to go down (opposite of up)
    
    # Direction should remain unchanged
    assert snake._direction == (0, -1)


def test_game_reset():
    """Test that the game can be reset correctly."""
    game = Game()
    
    # Modify some game state
    game._score = 50
    game._game_over = True
    game._snake.grow()
    
    # Reset the game
    game.reset_game()
    
    # Game state should be reset
    assert game.score == 0
    assert game.game_over is False
    assert len(game._snake.segments) == 1  # Should be back to initial size
    assert game._snake.head == (10, 7)  # Default starting position


def test_food_not_on_snake():
    """Test that generated food does not appear on snake segments."""
    snake_segments = [(10, 10), (11, 10), (12, 10)]
    food = Food(20, 15)
    
    # Generate food avoiding snake segments
    food.generate_food(snake_segments)
    
    # Food position should not overlap with snake segments
    assert food.position not in snake_segments