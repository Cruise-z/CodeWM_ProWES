"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert not game.running
    assert game.score == 0


def test_snake_movement():
    """Test that the Snake can move in different directions."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act & Assert
    # Test initial position
    assert snake.get_head_position() == initial_position
    
    # Test moving right (default direction)
    snake.move()
    expected_position = (100 + segment_size, 100)
    assert snake.get_head_position() == expected_position
    
    # Test changing direction to up
    snake.change_direction((0, -segment_size))
    snake.move()
    expected_position = (100 + segment_size, 100 - segment_size)
    assert snake.get_head_position() == expected_position


def test_food_generation():
    """Test that Food can be generated at valid positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    initial_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    # Position should be within grid bounds
    assert 0 <= initial_position[0] < grid_width * segment_size
    assert 0 <= initial_position[1] < grid_height * segment_size
    assert 0 <= new_position[0] < grid_width * segment_size
    assert 0 <= new_position[1] < grid_height * segment_size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Act & Assert
    # Test boundary collision with snake at boundary
    snake_at_boundary = Snake((0, 0), segment_size)
    assert collision.check_boundary_collision(snake_at_boundary) == True
    
    # Test boundary collision with snake inside bounds
    snake_inside = Snake((100, 100), segment_size)
    assert collision.check_boundary_collision(snake_inside) == False
    
    # Test self collision (snake with itself)
    snake_self_colliding = Snake((100, 100), segment_size)
    # Manually add a segment to make it collide with itself
    snake_self_colliding.segments.append((100, 100))
    assert collision.check_self_collision(snake_self_colliding) == True


def test_game_loop_integration():
    """Test integration of core components in a minimal game loop."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Act
    # Simulate one game tick
    game.handle_events()  # No events, should not crash
    game.update()         # Should update snake and check collisions
    game.render()         # Should render without errors
    
    # Assert
    # Game should still be running after one update
    assert game.running == True
    
    # Score should remain zero since no food was eaten
    assert game.score == 0


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    initial_length = 1
    segment_size = 20
    snake = Snake((100, 100), segment_size)
    
    # Act
    initial_segments = snake.get_all_segments()
    snake.grow()
    final_segments = snake.get_all_segments()
    
    # Assert
    assert len(initial_segments) == initial_length
    assert len(final_segments) == initial_length + 1
    assert final_segments[-1] == initial_segments[-1]  # Tail should be duplicated


def test_direction_change_prevention():
    """Test that snake cannot reverse direction into itself."""
    # Arrange
    segment_size = 20
    snake = Snake((100, 100), segment_size)
    
    # Act
    # Try to reverse direction (should be ignored)
    original_direction = snake.direction
    snake.change_direction((0, segment_size))  # Try to go down (reverse of right)
    
    # Assert
    assert snake.direction == original_direction  # Direction should not have changed


def test_snake_self_collision_detection():
    """Test that snake self-collision detection works correctly."""
    # Arrange
    segment_size = 20
    snake = Snake((100, 100), segment_size)
    
    # Act & Assert
    # Initially no self collision
    assert snake.check_self_collision() == False
    
    # Add a segment that would cause self collision
    snake.segments.append((100, 100))
    snake.segments.append((120, 100))
    
    # Now it should detect self collision
    assert snake.check_self_collision() == True