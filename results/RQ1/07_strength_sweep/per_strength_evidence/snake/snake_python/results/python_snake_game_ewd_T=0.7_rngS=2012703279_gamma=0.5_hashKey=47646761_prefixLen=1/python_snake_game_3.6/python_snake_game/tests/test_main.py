"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(grid_width=10, grid_height=8)
    
    assert game._grid_width == 10
    assert game._grid_height == 8
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False
    assert game._running is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(5, 5))
    
    # Initial position should be correct
    assert snake.get_position() == (5, 5)
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Head should have moved right
    assert snake.get_position() == (6, 5)
    
    # Get all segments
    segments = snake.get_segments()
    assert len(segments) == 1
    assert segments[0] == (6, 5)


def test_snake_growing():
    """Test snake growing functionality when eating food."""
    snake = Snake(initial_position=(5, 5))
    
    # Initial segments count
    initial_segments = snake.get_segments()
    assert len(initial_segments) == 1
    
    # Grow snake
    snake.grow()
    
    # Should have one more segment
    new_segments = snake.get_segments()
    assert len(new_segments) == 2
    assert new_segments[1] == (5, 5)  # Tail should be at original head position


def test_food_generation():
    """Test food position generation."""
    food = Food(grid_width=10, grid_height=8)
    
    # Food should have a position
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    
    # Position should be within grid bounds
    x, y = position
    assert 0 <= x < 10
    assert 0 <= y < 8


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision(grid_width=10, grid_height=8)
    
    # Create snake at position (5, 5)
    snake = Snake(initial_position=(5, 5))
    
    # Create food at same position
    food = Food(grid_width=10, grid_height=8)
    food._position = (5, 5)  # Force food to same position
    
    # Check collision - should be True
    assert collision.check_collision(snake, food) is True
    
    # Create food at different position
    food._position = (3, 3)  # Different position
    
    # Check collision - should be False
    assert collision.check_collision(snake, food) is False


def test_wall_collision():
    """Test wall collision detection."""
    collision = Collision(grid_width=5, grid_height=5)
    
    # Create snake at edge position
    snake = Snake(initial_position=(0, 2))  # At left edge
    
    # Should not collide with walls yet
    assert collision.check_wall_collision(snake) is False
    
    # Move snake to hit left wall
    snake.change_direction((-1, 0))
    snake.move()
    
    # Should now collide with left wall
    assert collision.check_wall_collision(snake) is True


def test_self_collision():
    """Test self-collision detection."""
    snake = Snake(initial_position=(5, 5))
    
    # Initially no self collision
    assert snake.check_collision_with_self() is False
    
    # Grow snake to create potential self collision
    snake.grow()
    
    # Still no self collision since we just added a segment
    assert snake.check_collision_with_self() is False
    
    # Manually create a situation where head would collide with body
    # This simulates a case that might occur during gameplay
    snake._segments = [(5, 5), (4, 5), (3, 5), (5, 5)]  # Head collides with segment at index 3
    
    # Should detect self collision
    assert snake.check_collision_with_self() is True


def test_game_over_conditions():
    """Test game over condition checking."""
    collision = Collision(grid_width=5, grid_height=5)
    
    # Create snake
    snake = Snake(initial_position=(2, 2))
    
    # Should not be game over initially
    assert collision.check_game_over(snake) is False
    
    # Create snake that hits wall
    wall_snake = Snake(initial_position=(0, 2))  # At left edge
    wall_snake.change_direction((-1, 0))  # Moving left
    wall_snake.move()  # Will go out of bounds
    
    # Should be game over due to wall collision
    assert collision.check_game_over(wall_snake) is True
    
    # Create snake that collides with itself
    self_collision_snake = Snake(initial_position=(5, 5))
    self_collision_snake._segments = [(5, 5), (4, 5), (3, 5), (5, 5)]
    
    # Should be game over due to self collision
    assert collision.check_game_over(self_collision_snake) is True


def test_runtime_wiring():
    """Test that all components can be imported and instantiated properly."""
    # Import all required components
    from python_snake_game import Game, Snake, Food, Collision
    
    # Create instances
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they're all the right type
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify they can be used together
    assert game._snake is snake
    assert game._food is food
    assert game._collision is collision


def test_core_rule_simple_movement():
    """Test a simple core rule: snake moves in the correct direction."""
    snake = Snake(initial_position=(3, 3))
    
    # Initial state
    initial_head = snake.get_position()
    assert initial_head == (3, 3)
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    
    # Head should have moved up
    new_head = snake.get_position()
    assert new_head == (3, 2)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    
    # Head should have moved back down
    final_head = snake.get_position()
    assert final_head == (3, 3)