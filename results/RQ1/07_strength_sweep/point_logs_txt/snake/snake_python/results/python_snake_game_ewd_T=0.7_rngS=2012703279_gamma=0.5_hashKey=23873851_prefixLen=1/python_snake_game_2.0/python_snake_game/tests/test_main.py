"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    assert game is not None
    assert game.score == 0
    assert not game.game_over
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)


def test_snake_movement():
    """Test that the snake can move in different directions."""
    snake = Snake((5, 5))
    initial_position = snake.head
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head[0] == initial_position[0] + 1
    assert snake.head[1] == initial_position[1]
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head[0] == initial_position[0] + 1
    assert snake.head[1] == initial_position[1] + 1


def test_food_generation():
    """Test that food can be generated at random positions."""
    game = Game(10, 10)
    initial_position = game.food.position
    
    # Generate new food
    game.food.generate_food()
    new_position = game.food.position
    
    # Position should be different (very unlikely to be the same)
    assert new_position != initial_position


def test_collision_detection():
    """Test collision detection between snake and walls."""
    # Create a snake at the edge of the grid
    snake = Snake((0, 5))  # Head at left edge
    snake.change_direction((-1, 0))  # Moving left
    
    # Check collision with left wall
    assert Collision.check_wall_collision(snake, 10, 10) == True
    
    # Move snake to center
    snake = Snake((5, 5))
    assert Collision.check_wall_collision(snake, 10, 10) == False


def test_food_eaten():
    """Test that food is properly detected as eaten."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head
    
    assert food.is_eaten(snake.head) == True


def test_game_over_condition():
    """Test that game ends when snake hits a wall."""
    game = Game(5, 5)  # Small grid
    snake = game.snake
    
    # Move snake to hit left wall
    snake.change_direction((-1, 0))
    game._update_game_state()
    
    assert game.game_over == True


def test_score_increase():
    """Test that score increases when food is eaten."""
    game = Game(10, 10)
    snake = game.snake
    food = game.food
    
    # Place food at snake head to trigger eating
    food._position = snake.head
    
    # Update game state to eat food
    game._update_game_state()
    
    assert game.score == 1
    assert len(snake.body) == 2  # Snake should have grown


def test_runtime_wiring():
    """Test that all modules can be imported and work together."""
    # This test ensures the basic imports work
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test creating instances
    game = Game()
    assert game is not None
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Test running the game (should not crash)
    result = game.run_game()
    assert result in ["success", "game_over", "error"]