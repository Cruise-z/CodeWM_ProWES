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
    
    # Test self collision detection
    snake_self_collision = Snake((100, 100), segment_size)
    # Manually add a segment that would cause self collision
    snake_self_collision.segments.append((100, 100))
    assert snake_self_collision.check_self_collision() == True


def test_game_loop_integration():
    """Test that the game can run without crashing during initialization."""
    # Arrange
    pygame.init()
    
    # Act
    game = Game()
    result = game.run_game()
    
    # Assert
    # The game should return "game_over" when it ends
    assert result == "game_over"
    
    # Cleanup
    pygame.quit()