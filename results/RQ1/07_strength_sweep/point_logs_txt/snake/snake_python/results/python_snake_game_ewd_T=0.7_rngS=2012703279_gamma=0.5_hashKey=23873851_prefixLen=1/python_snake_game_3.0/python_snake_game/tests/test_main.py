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
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake object can be initialized correctly."""
    snake = Snake()
    assert snake is not None
    assert len(snake.segments) == 1
    assert snake.head == (10, 10)
    assert snake.segments == [(10, 10)]


def test_food_initialization():
    """Test that the Food object can be initialized correctly."""
    food = Food()
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')


def test_collision_initialization():
    """Test that the Collision object can be initialized correctly."""
    collision = Collision()
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_game_state_getter():
    """Test that the game state getter returns expected data."""
    game = Game()
    state = game.get_game_state()
    
    assert isinstance(state, dict)
    assert "snake" in state
    assert "food" in state
    assert "score" in state
    assert "game_over" in state
    
    assert isinstance(state["snake"], list)
    assert isinstance(state["food"], tuple)
    assert isinstance(state["score"], int)
    assert isinstance(state["game_over"], bool)


def test_snake_movement():
    """Test that snake movement works correctly."""
    snake = Snake((5, 5))
    
    # Store initial state
    initial_head = snake.head
    initial_segments = snake.segments[:]
    
    # Move snake
    snake.move()
    
    # Check that head moved
    assert snake.head != initial_head
    assert snake.head == (6, 5)  # Moving right
    
    # Check that segments shifted
    assert len(snake.segments) == len(initial_segments)
    assert snake.segments[0] == (6, 5)  # New head
    assert snake.segments[1] == (5, 5)  # Old head becomes second segment


def test_snake_growth():
    """Test that snake growth works correctly."""
    snake = Snake((5, 5))
    
    # Store initial state
    initial_length = len(snake.segments)
    
    # Grow snake
    snake.grow()
    
    # Check that length increased
    assert len(snake.segments) == initial_length + 1
    assert snake.segments[-1] == (5, 5)  # New segment at tail


def test_food_regeneration():
    """Test that food regeneration works correctly."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Place food at snake head
    food._position = (5, 5)
    
    # Regenerate food, avoiding snake segments
    food.regenerate_food(snake.segments)
    
    # Check that food is not at snake head
    assert food.position != (5, 5)


def test_boundary_collision_detection():
    """Test boundary collision detection."""
    collision = Collision(10, 10)
    snake = Snake((-1, 5))  # Head out of bounds
    
    # Check collision with left boundary
    assert collision.check_boundary_collision(snake) == True
    
    # Move snake to valid position
    snake._segments = [(5, 5)]
    assert collision.check_boundary_collision(snake) == False
    
    # Check collision with top boundary
    snake._segments = [(5, -1)]
    assert collision.check_boundary_collision(snake) == True


def test_self_collision_detection():
    """Test self collision detection."""
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    
    # Add segments that create a self collision
    snake._segments = [(5, 5), (6, 5), (5, 5)]  # Head collides with body
    
    assert collision.check_self_collision(snake) == True
    
    # Add segments that don't create a self collision
    snake._segments = [(5, 5), (6, 5), (7, 5)]
    assert collision.check_self_collision(snake) == False


def test_food_collision_detection():
    """Test food collision detection."""
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    food = Food(10, 10)
    food._position = (5, 5)  # Same position as snake head
    
    assert collision.check_food_collision(snake, food) == True
    
    # Move food away
    food._position = (6, 5)
    assert collision.check_food_collision(snake, food) == False


def test_game_reset():
    """Test that game reset works correctly."""
    game = Game()
    
    # Modify game state
    game._score = 10
    game._game_over = True
    game._snake._segments = [(1, 1), (2, 2)]
    
    # Reset game
    game._reset_game()
    
    # Check that state was reset
    assert game._score == 0
    assert game._game_over == False
    assert game._snake.segments == [(10, 10)]
    assert len(game._food.position) == 2


def test_snake_direction_change():
    """Test that snake direction changes work correctly."""
    snake = Snake()
    
    # Store initial direction
    initial_direction = snake._direction
    
    # Change direction
    snake.change_direction((-1, 0))  # Left
    
    assert snake._direction == (-1, 0)
    
    # Try to prevent 180-degree turn (should not change)
    snake.change_direction((1, 0))  # Right (opposite)
    assert snake._direction == (-1, 0)  # Should remain unchanged
    
    # Change to different direction (valid)
    snake.change_direction((0, -1))  # Up
    assert snake._direction == (0, -1)


def test_move_snake():
    """Test the move_snake method."""
    game = Game()
    
    # Store initial state
    initial_snake_segments = game._snake.segments[:]
    initial_score = game._score
    
    # Move snake
    game.move_snake()
    
    # Check that snake moved
    assert game._snake.segments != initial_snake_segments
    
    # Check that score hasn't changed yet (no food eaten)
    assert game._score == initial_score


def test_game_run():
    """Test that the game can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run_game()
    
    assert result == "success"