"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be imported
and instantiated correctly, and that core functionality works as expected.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_import_and_instantiation():
    """Test that the Game class can be imported and instantiated."""
    # This test verifies the basic runtime wiring
    game = Game()
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    assert snake.head == initial_pos
    assert len(snake.segments) == 1
    assert snake.is_alive is True
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food()
    
    assert food.is_eaten is True
    assert food.position == (0, 0)


def test_collision_initialization():
    """Test that the Collision class can be instantiated."""
    collision = Collision()
    assert collision is not None


def test_snake_movement():
    """Test that the snake can move in different directions."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Store initial state
    initial_segments = snake.segments.copy()
    
    # Move snake
    snake.move()
    
    # Check that head moved correctly
    expected_head = (120, 100)  # Moving right by 20 pixels
    assert snake.head == expected_head
    
    # Check that segments were updated
    assert len(snake.segments) == 1  # Length should remain the same


def test_snake_growth():
    """Test that the snake grows when instructed."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Store initial state
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Check that length increased
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that food can be generated at valid positions."""
    food = Food()
    game_area = (800, 600)
    snake_segments = [(100, 100), (80, 100)]
    
    # Generate food
    food.generate_food(game_area, snake_segments)
    
    # Check that food is no longer marked as eaten
    assert food.is_eaten is False
    
    # Check that food position is valid (within bounds)
    x, y = food.position
    assert 0 <= x < game_area[0]
    assert 0 <= y < game_area[1]


def test_snake_direction_change():
    """Test that the snake can change direction."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Move snake
    snake.move()
    
    # Check that head moved up
    expected_head = (100, 80)  # Moving up by 20 pixels
    assert snake.head == expected_head


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple scenario for testing
    snake = Snake((100, 100))
    food = Food()
    food.generate_food((800, 600), [])
    
    # Test snake-food collision (should be true when they're at same position)
    snake._segments = [(100, 100)]  # Place snake at same position as food
    
    # This would normally be called through the game loop
    collision_result = Collision.check_snake_food_collision(snake, food)
    assert collision_result is True


def test_game_over_conditions():
    """Test that game over conditions are handled correctly."""
    # Test boundary collision
    snake = Snake((0, 0))
    # Move snake to hit boundary
    snake.change_direction((-1, 0))  # Move left
    snake.move()
    
    # Check if snake is dead due to boundary collision
    boundaries = (800, 600)
    collision_result = Collision.check_snake_boundary_collision(snake, boundaries)
    assert collision_result is True


def test_score_tracking():
    """Test that score is tracked correctly."""
    game = Game()
    
    # Initially score should be 0
    assert game.get_score() == 0
    
    # Simulate scoring by manually increasing score
    game._score = 10
    assert game.get_score() == 10
    
    # Check game over status
    assert game.is_game_over() is False


def test_reset_functionality():
    """Test that game reset works correctly."""
    game = Game()
    
    # Modify game state
    game._score = 50
    game._game_over = True
    
    # Reset game
    game._reset_game()
    
    # Check that game state was reset
    assert game.get_score() == 0
    assert game.is_game_over() is False
    assert game._snake.is_alive is True
    assert game._food.is_eaten is True