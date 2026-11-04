"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It tests the integration between the main game components without requiring
a graphical interface.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    initial_speed = 10
    
    # Act
    game = Game(screen_width, screen_height, segment_size, initial_speed)
    
    # Assert
    assert game.score == 0
    assert game.game_over is False
    assert game._screen_width == screen_width
    assert game._screen_height == screen_height
    assert game._segment_size == segment_size
    assert game._initial_speed == initial_speed


def test_snake_movement():
    """Test that the Snake moves correctly."""
    # Arrange
    initial_position = (100, 100)
    initial_direction = (1, 0)  # Moving right
    segment_size = 20
    snake = Snake(initial_position, initial_direction, segment_size)
    
    # Act
    snake.move()
    
    # Assert
    expected_position = (120, 100)  # Should have moved 20 pixels to the right
    assert snake.head == expected_position
    assert len(snake.segments) == 1  # Should still have one segment


def test_snake_growth():
    """Test that the Snake grows correctly when eating food."""
    # Arrange
    initial_position = (100, 100)
    initial_direction = (1, 0)
    segment_size = 20
    snake = Snake(initial_position, initial_direction, segment_size)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == 2  # Should now have two segments
    assert snake.segments[1] == initial_position  # New segment should be at old head position


def test_food_generation():
    """Test that Food generates at a valid position."""
    # Arrange
    segment_size = 20
    screen_width = 800
    screen_height = 600
    food = Food(segment_size, screen_width, screen_height)
    
    # Act
    original_position = food.position
    food.generate_food()
    
    # Assert
    # The new position should be different from the original
    assert food.position != original_position
    # Position should be within screen bounds
    assert 0 <= food.position[0] < screen_width
    assert 0 <= food.position[1] < screen_height
    # Position should be aligned to grid
    assert food.position[0] % segment_size == 0
    assert food.position[1] % segment_size == 0


def test_collision_detection():
    """Test that Collision detection works correctly."""
    # Arrange
    segment_size = 20
    collision_handler = Collision(segment_size)
    
    # Test collision with food
    snake_segments = [(100, 100)]  # Head at (100, 100)
    food_position = (100, 100)  # Food at same position
    
    # Act & Assert
    assert collision_handler.check_collision(snake_segments, food_position) is True
    
    # Test no collision with food
    food_position = (120, 100)  # Food at different position
    assert collision_handler.check_collision(snake_segments, food_position) is False
    
    # Test self collision
    snake_segments_with_collision = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    assert collision_handler.check_self_collision(snake_segments_with_collision) is True
    
    # Test no self collision
    snake_segments_no_collision = [(100, 100), (80, 100), (60, 100)]
    assert collision_handler.check_self_collision(snake_segments_no_collision) is False


def test_game_over_condition():
    """Test that the game correctly detects self-collision."""
    # Arrange
    game = Game()
    
    # Mock snake to have a self-collision
    # Create a snake that will collide with itself after moving
    snake_segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with last segment
    
    # Act
    # Manually set up the snake segments to simulate self-collision
    game._snake._segments = snake_segments
    
    # Call update to trigger collision check
    # Since we're not calling the full game loop, we need to manually check
    # the collision logic
    collision_result = game._collision.check_self_collision(game._snake.segments)
    
    # Assert
    assert collision_result is True
    assert game.game_over is True


def test_score_increase():
    """Test that score increases when snake eats food."""
    # Arrange
    game = Game()
    
    # Mock the snake to be at the same position as food
    # This simulates a collision with food
    game._snake._segments = [game._food.position]
    
    # Store initial score
    initial_score = game.score
    
    # Act
    # Call update to process the collision
    game._update()
    
    # Assert
    assert game.score == initial_score + 1
    assert game._speed == game._initial_speed + 1  # Speed should increase


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock.tick')
def test_run_game(mock_clock_tick, mock_flip, mock_event_get):
    """Test that run_game executes without errors."""
    # Arrange
    game = Game()
    
    # Mock pygame events to simulate game exit
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    
    # Mock the clock tick to avoid delays
    mock_clock_tick.return_value = None
    
    # Mock flip to avoid rendering issues
    mock_flip.return_value = None
    
    # Act
    result = game.run_game()
    
    # Assert
    assert result == "quit"


def test_handle_input():
    """Test that keyboard input changes snake direction correctly."""
    # Arrange
    game = Game()
    
    # Act
    # Simulate pressing UP arrow key
    game._handle_input(pygame.K_UP)
    
    # Assert
    assert game._snake.direction == (0, -1)  # Should be moving up


def test_game_speed_increase():
    """Test that game speed increases as score increases."""
    # Arrange
    game = Game()
    
    # Act
    # Simulate eating multiple foods to increase score
    for i in range(10):  # Eat 10 foods
        game._snake._segments = [game._food.position]  # Simulate collision
        game._update()  # Process the collision
    
    # Assert
    # Speed should increase every 5 foods (10/5 = 2 increments)
    expected_speed = game._initial_speed + 2
    assert game._speed == expected_speed
    # But should not exceed maximum speed of 30
    assert game._speed <= 30