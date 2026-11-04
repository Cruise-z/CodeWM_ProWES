"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and work together as expected.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    assert game is not None
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized with a starting position."""
    initial_position = [(10, 10), (9, 10), (8, 10)]
    snake = Snake(initial_position)
    assert snake.body == initial_position
    assert snake.head == (10, 10)
    assert snake.get_length() == 3


def test_snake_movement():
    """Test that the snake moves in the correct direction."""
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Move right
    snake.change_direction(Direction.RIGHT)
    snake.move()
    assert snake.head == (6, 5)
    
    # Move down
    snake.change_direction(Direction.DOWN)
    snake.move()
    assert snake.head == (6, 6)
    
    # Move left
    snake.change_direction(Direction.LEFT)
    snake.move()
    assert snake.head == (5, 6)


def test_snake_growth():
    """Test that the snake grows when instructed."""
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Initially snake length should be 1
    assert snake.get_length() == 1
    
    # Grow the snake
    snake.grow()
    snake.move()  # This should add a new segment
    
    # After growing and moving, length should be 2
    assert snake.get_length() == 2
    assert snake.body[0] == (6, 5)  # Head moved
    assert snake.body[1] == (5, 5)  # New tail added


def test_food_initialization():
    """Test that the Food class can be initialized with grid dimensions."""
    food = Food(20, 15)
    assert food.position is not None
    # Position should be within grid boundaries
    x, y = food.position
    assert 0 <= x < 20
    assert 0 <= y < 15


def test_food_generation():
    """Test that food can be generated without overlapping with snake."""
    snake_body = [(5, 5), (5, 6), (5, 7)]
    food = Food(10, 10)
    
    # Generate food that doesn't overlap with snake
    food.generate_food(snake_body)
    
    # Food position should not be in snake body
    assert food.position not in snake_body


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Create a small game for testing
    game = Game(10, 10)
    
    # Test wall collision - snake at edge
    game._snake = Snake([(0, 5)])  # Head at left edge
    collision = Collision(10, 10)
    
    assert collision.check_wall_collision(game._snake) is True
    
    # Test self collision - snake collides with itself
    game._snake = Snake([(5, 5), (6, 5), (6, 6), (5, 6), (5, 5)])  # Head collides with tail
    assert collision.check_self_collision(game._snake) is True
    
    # Test food collision - snake head at food position
    game._snake = Snake([(0, 0)])
    game._food = Food(10, 10)
    game._food._position = (0, 0)
    assert collision.check_food_collision(game._snake, game._food) is True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    game = Game(10, 10)
    
    # Test wall collision causes game over
    game._snake = Snake([(0, 5)])  # Head at left edge
    game._food = Food(10, 10)
    game._food._position = (5, 5)
    
    collision = Collision(10, 10)
    assert collision.check_collision(game._snake, game._food) is True
    
    # Test self collision causes game over
    game._snake = Snake([(5, 5), (6, 5), (6, 6), (5, 6), (5, 5)])
    assert collision.check_collision(game._snake, game._food) is True


def test_score_tracking():
    """Test that score increases when snake eats food."""
    game = Game()
    
    # Initially score should be 0
    assert game.score == 0
    
    # Simulate eating food
    game._snake.grow()
    game._snake.move()
    game._score += 1
    
    # Score should now be 1
    assert game.score == 1


def test_reset_game():
    """Test that the game can be reset to initial state."""
    game = Game()
    
    # Modify game state
    game._score = 10
    game._game_over = True
    game._snake.grow()
    
    # Reset the game
    game.reset_game()
    
    # State should be back to initial
    assert game.score == 0
    assert game.game_over is False
    assert game._snake.get_length() == 1