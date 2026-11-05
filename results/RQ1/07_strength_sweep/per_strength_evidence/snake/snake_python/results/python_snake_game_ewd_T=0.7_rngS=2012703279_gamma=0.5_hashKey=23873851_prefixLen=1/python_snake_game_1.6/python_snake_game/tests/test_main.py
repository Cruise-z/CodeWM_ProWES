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
    """Test that the game initializes correctly with default parameters."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_width == 20
    assert game._grid_height == 20
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_game_state_after_initialization():
    """Test that game state is properly initialized after calling _initialize_game."""
    game = Game()
    game._initialize_game()
    
    # Check snake is reset to default position
    expected_snake_segments = [(5, 5), (4, 5), (3, 5)]
    assert game._snake.segments == expected_snake_segments
    
    # Check food position is valid
    food_pos = game._food.position
    assert 0 <= food_pos[0] < game._grid_width
    assert 0 <= food_pos[1] < game._grid_height
    
    # Check score is reset
    assert game._score == 0
    
    # Check game over flag is reset
    assert game._game_over is False


def test_snake_movement():
    """Test that snake moves correctly in its current direction."""
    game = Game()
    original_segments = game._snake.segments[:]
    
    # Move the snake
    game._update_game_state()
    
    # Check that snake moved (head position changed)
    new_head_x, new_head_y = game._snake.head
    old_head_x, old_head_y = original_segments[0]
    
    # Since initial direction is right (1, 0), head should move right
    assert new_head_x == old_head_x + 1
    assert new_head_y == old_head_y
    
    # Check that the tail was removed (length should be same)
    assert len(game._snake.segments) == len(original_segments)


def test_food_generation():
    """Test that food generates at a valid position."""
    game = Game()
    original_food_pos = game._food.position
    
    # Generate new food
    game._food.generate_food()
    
    # Check new food position is valid
    new_food_pos = game._food.position
    assert 0 <= new_food_pos[0] < game._grid_width
    assert 0 <= new_food_pos[1] < game._grid_height
    
    # It's possible but unlikely that food stays in same position
    # So we don't assert it's different, just that it's valid


def test_collision_detection_with_boundaries():
    """Test collision detection when snake hits boundaries."""
    # Create a snake at boundary position
    snake = Snake([(0, 0)])  # Head at top-left corner
    food = Food(10, 10)
    
    # Check collision with left boundary
    result = Collision.check_boundary_collision(snake, 10, 10)
    assert result is True
    
    # Move snake to valid position
    snake.change_direction((1, 0))  # Move right
    snake.move()
    
    # Check no collision
    result = Collision.check_boundary_collision(snake, 10, 10)
    assert result is False


def test_collision_detection_with_self():
    """Test collision detection when snake collides with itself."""
    # Create a snake that will collide with itself
    snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5), (1, 5)])
    # Move head to intersect with body
    snake.change_direction((0, 1))  # Move up
    snake.move()  # Head moves to (5, 6)
    snake.move()  # Head moves to (5, 7) - now it intersects with (5, 6)
    
    # Check collision with self
    result = Collision.check_self_collision(snake)
    assert result is True


def test_collision_detection_with_food():
    """Test collision detection when snake eats food."""
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    # Position food at snake head
    food._position = (5, 5)
    
    # Check collision with food
    result = Collision.check_food_collision(snake, food)
    assert result is True


def test_game_play_round_integration():
    """Test a complete play round to ensure all components integrate properly."""
    game = Game()
    original_score = game.score
    
    # Play a round
    game._play_round()
    
    # Score should remain unchanged since no food was eaten
    assert game.score == original_score
    
    # Game should not be over yet
    assert game.game_over is False
    
    # Snake should have moved
    assert len(game._snake.segments) == 3  # Default length


def test_game_restart():
    """Test that restarting the game resets everything properly."""
    game = Game()
    
    # Modify game state
    game._score = 50
    game._game_over = True
    game._snake.grow()
    
    # Restart game
    game.restart_game()
    
    # Check that everything is reset
    assert game.score == 0
    assert game.game_over is False
    assert len(game._snake.segments) == 3  # Default length


def test_snake_growth():
    """Test that snake grows when it eats food."""
    snake = Snake([(5, 5)])
    original_length = len(snake.segments)
    
    # Grow snake
    snake.grow()
    
    # Check that snake grew
    assert len(snake.segments) == original_length + 1


def test_snake_direction_change():
    """Test that snake changes direction correctly."""
    snake = Snake()
    original_direction = snake._direction
    
    # Change direction
    snake.change_direction((-1, 0))  # Left
    
    # Check direction changed
    assert snake._direction == (-1, 0)
    
    # Try to prevent 180-degree turn (should not change direction)
    snake.change_direction((1, 0))  # Right (opposite of current)
    assert snake._direction == (-1, 0)  # Should remain left


def test_food_reset():
    """Test that food resets correctly with new grid dimensions."""
    food = Food(10, 10)
    original_pos = food.position
    
    # Reset with new dimensions
    food.reset(20, 20)
    
    # Check new dimensions
    assert food._grid_width == 20
    assert food._grid_height == 20
    
    # Position should be valid for new grid
    new_pos = food.position
    assert 0 <= new_pos[0] < 20
    assert 0 <= new_pos[1] < 20


def test_get_game_state():
    """Test that get_game_state returns correct information."""
    game = Game()
    
    state = game.get_game_state()
    
    assert "snake_segments" in state
    assert "food_position" in state
    assert "score" in state
    assert "game_over" in state
    
    # Check values
    assert state["score"] == 0
    assert state["game_over"] is False
    assert len(state["snake_segments"]) == 3  # Default length
    assert 0 <= state["food_position"][0] < game._grid_width
    assert 0 <= state["food_position"][1] < game._grid_height