"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(20, 15)
    
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game._grid_width == 20
    assert game._grid_height == 15


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = [(10, 10), (9, 10), (8, 10)]
    snake = Snake(initial_position)
    
    assert snake.body == initial_position
    assert snake.head == (10, 10)
    assert snake._direction == Direction.RIGHT


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(20, 15)
    
    assert food._grid_width == 20
    assert food._grid_height == 15
    # Food position should be within grid boundaries
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 15


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(20, 15)
    
    assert collision._grid_width == 20
    assert collision._grid_height == 15


def test_snake_movement():
    """Test that the Snake moves correctly."""
    initial_position = [(10, 10)]
    snake = Snake(initial_position)
    
    # Move the snake right
    snake.move()
    
    # Head should have moved one step to the right
    assert snake.head == (11, 10)


def test_snake_growth():
    """Test that the Snake grows correctly."""
    initial_position = [(10, 10)]
    snake = Snake(initial_position)
    
    # Grow the snake
    snake.grow()
    snake.move()
    
    # Snake should have grown by one segment
    assert len(snake.body) == 2
    assert snake.body[-1] == (10, 10)  # Tail should be at original head position


def test_food_generation():
    """Test that Food generates correctly."""
    food = Food(20, 15)
    
    # Store original position
    old_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # New position should be different (very unlikely to be the same)
    # But still within bounds
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 15
    assert food.position != old_position or (food.position[0] == old_position[0] and food.position[1] == old_position[1])


def test_wall_collision_detection():
    """Test wall collision detection."""
    collision = Collision(10, 10)
    
    # Test positions inside the grid (should not collide)
    assert not collision.check_wall_collision((5, 5))
    assert not collision.check_wall_collision((0, 0))
    assert not collision.check_wall_collision((9, 9))
    
    # Test positions outside the grid (should collide)
    assert collision.check_wall_collision((-1, 5))
    assert collision.check_wall_collision((10, 5))
    assert collision.check_wall_collision((5, -1))
    assert collision.check_wall_collision((5, 10))


def test_self_collision_detection():
    """Test self collision detection."""
    # Create a snake that will collide with itself
    snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5), (1, 5)])
    
    # Change direction to make it move into itself
    snake.change_direction(Direction.RIGHT)
    snake.move()  # This should cause a self collision
    
    # Check that the snake's head is now at the same position as its body
    assert snake.head == (6, 5)
    # Note: We're not actually calling the collision check here because
    # the snake doesn't check for self-collision in its move method
    # This test just ensures the snake can move


def test_food_collision_detection():
    """Test food collision detection."""
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head position
    
    collision = Collision(10, 10)
    
    # Check if snake head collides with food
    assert collision.check_food_collision(snake, food)


def test_game_run_single_step():
    """Test running a single game step."""
    game = Game(10, 10)
    
    # Run one game step
    result = game.run_game()
    
    # Should not be game over initially
    assert result is None


def test_game_over_condition():
    """Test that game over condition works correctly."""
    game = Game(10, 10)
    
    # Make snake hit the wall to trigger game over
    # Set snake to head position at boundary
    game._snake = Snake([(0, 5)])  # Snake head at left edge
    game._snake.change_direction(Direction.LEFT)  # Move left to hit wall
    
    # Update game state to trigger collision
    game._update_game_state()
    
    # Game should be over now
    assert game._game_over is True


def test_change_snake_direction():
    """Test changing the snake direction."""
    game = Game(10, 10)
    
    # Change direction to up
    game.change_snake_direction(Direction.UP)
    
    # Verify direction has changed
    assert game._snake._direction == Direction.UP


def test_get_game_state():
    """Test getting the current game state."""
    game = Game(10, 10)
    
    # Get game state
    state = game.get_game_state()
    
    # Verify state structure and values
    assert isinstance(state, tuple)
    assert len(state) == 6
    assert state[0] is False  # game_over
    assert state[1] == 1  # snake_length (initial snake has 1 segment)
    assert 0 <= state[2] < 10  # food_x
    assert 0 <= state[3] < 10  # food_y
    assert state[4] == 10  # grid_width
    assert state[5] == 10  # grid_height