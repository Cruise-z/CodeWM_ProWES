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
    game = Game()
    
    # Act & Assert
    assert game is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act & Assert
    assert snake is not None
    assert snake.segment_size == segment_size
    assert snake.segments[0] == initial_position
    assert snake.direction == (segment_size, 0)  # Moving right by default


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange
    grid_width = 20
    grid_height = 15
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act & Assert
    assert food is not None
    assert food.grid_width == grid_width
    assert food.grid_height == grid_height
    assert food.segment_size == segment_size
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    # Arrange
    grid_width = 20
    grid_height = 15
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Act & Assert
    assert collision is not None
    assert collision.grid_width == grid_width
    assert collision.grid_height == grid_height
    assert collision.segment_size == segment_size


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    snake = Snake((100, 100), 20)
    
    # Act
    initial_head = snake.get_head_position()
    snake.move()
    new_head = snake.get_head_position()
    
    # Assert
    assert new_head == (120, 100)  # Should have moved right by 20 pixels
    assert len(snake.get_all_segments()) == 1  # Length should remain 1


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    # Arrange
    snake = Snake((100, 100), 20)
    
    # Act
    initial_length = len(snake.get_all_segments())
    snake.grow()
    new_length = len(snake.get_all_segments())
    
    # Assert
    assert new_length == initial_length + 1
    assert snake.get_all_segments()[-1] == (100, 100)  # New segment at tail


def test_food_generation():
    """Test that food can be generated at a valid position."""
    # Arrange
    food = Food(20, 15, 20)
    initial_position = food.get_position()
    
    # Act
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert new_position != initial_position  # Position should change
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_boundary_collision_detection():
    """Test that boundary collision is detected correctly."""
    # Arrange
    collision = Collision(20, 15, 20)
    
    # Act & Assert - Inside boundary should not collide
    assert collision.check_boundary_collision((100, 100)) is False
    
    # Act & Assert - Outside boundary should collide
    assert collision.check_boundary_collision((-10, 100)) is True
    assert collision.check_boundary_collision((100, -10)) is True
    assert collision.check_boundary_collision((400, 100)) is True
    assert collision.check_boundary_collision((100, 300)) is True


def test_self_collision_detection():
    """Test that self collision is detected correctly."""
    # Arrange
    collision = Collision(20, 15, 20)
    
    # Act & Assert - Empty segments should not collide
    assert collision.check_self_collision([]) is False
    
    # Act & Assert - Single segment should not collide with itself
    assert collision.check_self_collision([(100, 100)]) is False
    
    # Act & Assert - Head colliding with body should collide
    segments_with_collision = [(100, 100), (80, 100), (60, 100), (100, 100)]
    assert collision.check_self_collision(segments_with_collision) is True
    
    # Act & Assert - No collision should return False
    segments_without_collision = [(100, 100), (80, 100), (60, 100), (40, 100)]
    assert collision.check_self_collision(segments_without_collision) is False


def test_food_collision_detection():
    """Test that food collision is detected correctly."""
    # Arrange
    collision = Collision(20, 15, 20)
    
    # Act & Assert - Same positions should collide
    assert collision.check_food_collision((100, 100), (100, 100)) is True
    
    # Act & Assert - Different positions should not collide
    assert collision.check_food_collision((100, 100), (120, 100)) is False


def test_game_restart():
    """Test that the game can be restarted correctly."""
    # Arrange
    game = Game()
    
    # Act - Simulate some game state changes
    game.score = 50
    game.game_over = True
    
    # Act - Restart the game
    game.restart_game()
    
    # Assert
    assert game.score == 0
    assert game.game_over is False
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None


def test_snake_direction_change():
    """Test that snake direction can be changed correctly."""
    # Arrange
    snake = Snake((100, 100), 20)
    
    # Act - Change direction to up
    snake.change_direction((0, -20))
    current_direction = snake.direction
    
    # Assert
    assert current_direction == (0, -20)
    
    # Act - Try to reverse direction (should not change)
    snake.change_direction((0, 20))
    current_direction = snake.direction
    
    # Assert - Direction should remain unchanged due to prevention of 180-degree turn
    assert current_direction == (0, -20)
    
    # Act - Change to left direction
    snake.change_direction((-20, 0))
    current_direction = snake.direction
    
    # Assert
    assert current_direction == (-20, 0)


def test_snake_get_positions():
    """Test that snake position getters work correctly."""
    # Arrange
    snake = Snake((100, 100), 20)
    
    # Act
    head_position = snake.get_head_position()
    all_segments = snake.get_all_segments()
    
    # Assert
    assert head_position == (100, 100)
    assert all_segments == [(100, 100)]
    assert len(all_segments) == 1