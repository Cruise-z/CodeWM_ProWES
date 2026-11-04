"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default values."""
    game = Game()
    
    assert game is not None
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._game_over is False
    assert game._score == 0


def test_snake_initialization():
    """Test that the Snake class can be initialized with default values."""
    initial_pos = (10, 7)
    initial_dir = (1, 0)
    snake = Snake(initial_pos, initial_dir)
    
    assert snake is not None
    assert snake.get_head() == initial_pos
    assert snake.get_direction() == initial_dir
    assert len(snake.get_body()) == 1


def test_food_initialization():
    """Test that the Food class can be initialized with default values."""
    grid_width = 20
    grid_height = 15
    food = Food(grid_width, grid_height)
    
    assert food is not None
    pos = food.get_position()
    assert 0 <= pos[0] < grid_width
    assert 0 <= pos[1] < grid_height


def test_collision_initialization():
    """Test that the Collision class can be instantiated."""
    collision = Collision()
    
    assert collision is not None


def test_game_run_method_signature():
    """Test that the Game class has the expected run_game method."""
    game = Game()
    
    # Should have run_game method
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))


def test_snake_move_method():
    """Test that the Snake can move in the expected direction."""
    initial_pos = (10, 7)
    initial_dir = (1, 0)
    snake = Snake(initial_pos, initial_dir)
    
    # Store original body
    original_body = snake.get_body().copy()
    
    # Move the snake
    snake.move()
    
    # Head should have moved one step in the direction
    new_head = snake.get_head()
    expected_head = (original_body[0][0] + initial_dir[0], 
                     original_body[0][1] + initial_dir[1])
    
    assert new_head == expected_head


def test_snake_change_direction():
    """Test that the Snake can change direction properly."""
    initial_pos = (10, 7)
    initial_dir = (1, 0)
    snake = Snake(initial_pos, initial_dir)
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    assert snake.get_direction() == (0, -1)
    
    # Try to change to opposite direction (should not work)
    snake.change_direction((0, 1))
    
    # Direction should remain unchanged
    assert snake.get_direction() == (0, -1)


def test_snake_grow():
    """Test that the Snake grows when grow() is called."""
    initial_pos = (10, 7)
    initial_dir = (1, 0)
    snake = Snake(initial_pos, initial_dir)
    
    initial_body_length = len(snake.get_body())
    
    # Grow the snake
    snake.grow()
    
    # Move to see if tail is preserved
    snake.move()
    
    # Body length should be increased by 1
    assert len(snake.get_body()) == initial_body_length + 1


def test_food_generation():
    """Test that Food generates new positions."""
    grid_width = 20
    grid_height = 15
    food = Food(grid_width, grid_height)
    
    # Get initial position
    initial_pos = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Position should be different (very high probability)
    new_pos = food.get_position()
    
    # Just check that it's within bounds (basic sanity check)
    assert 0 <= new_pos[0] < grid_width
    assert 0 <= new_pos[1] < grid_height


def test_collision_detection_wall():
    """Test that collision detection works for wall collisions."""
    # Create a snake near the wall
    snake = Snake((0, 7), (-1, 0))  # Moving left from edge
    food = Food(20, 15)
    
    # Check collision results
    results = Collision.check_collision(snake, food, 20, 15)
    
    assert results["wall_collision"] is True
    assert results["head_collision"] is False
    assert results["food_collision"] is False


def test_collision_detection_self():
    """Test that collision detection works for self-collisions."""
    # Create a snake that will collide with itself
    snake = Snake((10, 7), (1, 0))
    
    # Move snake so that head will collide with body
    snake.move()
    snake.change_direction((0, 1))
    snake.move()
    snake.change_direction((-1, 0))
    snake.move()
    snake.change_direction((0, -1))
    snake.move()
    
    # Now move again to cause head collision
    snake.move()
    
    food = Food(20, 15)
    results = Collision.check_collision(snake, food, 20, 15)
    
    assert results["head_collision"] is True
    assert results["wall_collision"] is False
    assert results["food_collision"] is False


def test_collision_detection_food():
    """Test that collision detection works for food collisions."""
    # Create a snake positioned at food location
    snake = Snake((5, 5), (1, 0))
    food = Food(20, 15)
    # Set food to same position as snake head for test
    # We'll modify food position directly for this test
    food._position = (5, 5)
    
    results = Collision.check_collision(snake, food, 20, 15)
    
    assert results["food_collision"] is True
    assert results["head_collision"] is False
    assert results["wall_collision"] is False


def test_game_over_check():
    """Test that game over condition is properly detected."""
    # Create a snake near the wall
    snake = Snake((0, 7), (-1, 0))  # Moving left from edge
    food = Food(20, 15)
    
    # Check game over condition
    game_over = Collision.check_game_over(snake, food, 20, 15)
    
    assert game_over is True


def test_food_eaten_check():
    """Test that food eaten detection works correctly."""
    # Create a snake positioned at food location
    snake = Snake((5, 5), (1, 0))
    food = Food(20, 15)
    # Set food to same position as snake head for test
    food._position = (5, 5)
    
    # Check if food was eaten
    eaten = Collision.check_food_eaten(snake, food)
    
    assert eaten is True


def test_game_reset():
    """Test that the game can be reset to initial state."""
    game = Game()
    
    # Modify some game state
    game._score = 10
    game._game_over = True
    
    # Reset the game
    game.reset_game()
    
    assert game._score == 0
    assert game._game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_get_score():
    """Test that get_score method returns correct value."""
    game = Game()
    game._score = 5
    
    assert game.get_score() == 5


def test_is_game_over():
    """Test that is_game_over method returns correct value."""
    game = Game()
    game._game_over = True
    
    assert game.is_game_over() is True
    
    game._game_over = False
    assert game.is_game_over() is False