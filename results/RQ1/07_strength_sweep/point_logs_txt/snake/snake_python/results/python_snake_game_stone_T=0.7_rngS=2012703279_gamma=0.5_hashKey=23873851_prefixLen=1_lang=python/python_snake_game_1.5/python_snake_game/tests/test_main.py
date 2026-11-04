"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It focuses on the integration between the main components without UI dependencies.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # Horizontal snake
    
    # Test initial state
    assert snake.head == (5, 5)
    assert snake.segments == [(5, 5), (4, 5), (3, 5)]
    
    # Move right
    result = snake.move()
    assert result == "success"
    assert snake.head == (6, 5)
    assert snake.segments == [(6, 5), (5, 5), (4, 5)]


def test_snake_growth():
    """Test snake growth when eating food."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Grow the snake
    result = snake.grow()
    assert result == "success"
    assert snake.segments == [(5, 5), (4, 5), (3, 5), (3, 5)]  # Tail duplicated


def test_food_generation():
    """Test food position generation."""
    food = Food(10, 10)
    
    # Generate new food
    result = food.generate_food()
    assert result == "success"
    
    # Position should be within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_collision_detection_with_food():
    """Test collision detection when snake eats food."""
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food where snake is
    
    # Check collision - should detect food collision
    collision = Collision.check_collision(snake, food, 10, 10)
    assert collision is True


def test_collision_detection_with_self():
    """Test collision detection when snake collides with itself."""
    snake = Snake([(5, 5), (4, 5), (5, 5)])  # Self-collision at head
    food = Food(10, 10)
    
    # Check collision - should detect self collision
    collision = Collision.check_collision(snake, food, 10, 10)
    assert collision is True


def test_collision_detection_with_boundary():
    """Test collision detection when snake hits boundary."""
    snake = Snake([(0, 5)])  # Head at left boundary
    food = Food(10, 10)
    
    # Check collision - should detect boundary collision
    collision = Collision.check_collision(snake, food, 10, 10)
    assert collision is True


def test_game_update_with_food_collision():
    """Test game update when snake eats food."""
    game = Game(10, 10)
    
    # Place food where snake head is
    game._food._position = game._snake.head
    
    # Update game
    result = game.update()
    assert result == "success"
    assert game.score == 10  # Score should increase
    assert len(game._snake.segments) == 4  # Snake should grow


def test_game_update_with_self_collision():
    """Test game update when snake collides with itself."""
    # Create a snake that will collide with itself
    game = Game(10, 10)
    game._snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (1, 4), (1, 3), (1, 2), (1, 1), (2, 1), (3, 1), (4, 1), (5, 1), (6, 1), (7, 1), (8, 1), (9, 1), (9, 2), (9, 3), (9, 4), (9, 5), (8, 5), (7, 5), (6, 5), (5, 5)])  # This will cause self-collision after some moves
    
    # Manually set up a scenario where snake will collide with itself
    # We'll simulate the situation by directly manipulating snake segments
    game._snake._segments = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (1, 4), (1, 3), (1, 2), (1, 1), (2, 1), (3, 1), (4, 1), (5, 1), (6, 1), (7, 1), (8, 1), (9, 1), (9, 2), (9, 3), (9, 4), (9, 5), (8, 5), (7, 5), (6, 5), (5, 5)]
    
    # Move snake to trigger self-collision
    result = game.update()
    assert result == "success"
    assert game.game_over is True


def test_game_reset():
    """Test resetting the game to initial state."""
    game = Game(10, 10)
    
    # Modify game state
    game._score = 50
    game._game_over = True
    game._snake = Snake([(10, 10), (9, 10), (8, 10)])
    
    # Reset game
    result = game.reset_game()
    assert result == "success"
    assert game.score == 0
    assert game.game_over is False
    assert len(game._snake.segments) == 3  # Default snake length
    assert game._snake.head == (5, 10)  # Default head position


def test_main_function_integration():
    """Test the main function integration (basic runtime wiring)."""
    # This tests that the main entry point can be called without errors
    # and that it returns the expected status
    from Main import main
    
    # Since we're not testing pygame UI, we'll test the core logic path
    # The main function should return "success" when no exceptions occur
    result = main()
    assert result == "success"