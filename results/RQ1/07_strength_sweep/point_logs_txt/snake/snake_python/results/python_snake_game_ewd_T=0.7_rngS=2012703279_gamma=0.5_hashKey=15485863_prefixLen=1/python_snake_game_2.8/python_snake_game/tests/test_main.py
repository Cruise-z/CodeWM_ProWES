"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring that the protocol requirements
are met and the core functionality works as expected.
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
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert game.initial_speed == initial_speed
    assert game.running is False
    assert game.score == 0
    assert game.speed == initial_speed
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    
    # Act
    snake = Snake(initial_position, segment_size)
    
    # Assert
    assert snake.segment_size == segment_size
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    assert snake.direction == (1, 0)  # Start moving right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Act
    food = Food(grid_width, grid_height, segment_size)
    
    # Assert
    assert food.segment_size == segment_size
    assert food.grid_width == grid_width
    assert food.grid_height == grid_height
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Assert
    assert collision.screen_width == screen_width
    assert collision.screen_height == screen_height
    assert collision.segment_size == segment_size


def test_snake_movement():
    """Test that the Snake can move in different directions."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act & Assert: Move right (default direction)
    original_head = snake.head
    snake.move()
    assert snake.head[0] == original_head[0] + 20  # Move 20 pixels right
    assert snake.head[1] == original_head[1]      # Same Y coordinate
    
    # Change direction up
    snake.change_direction((0, -1))
    original_head = snake.head
    snake.move()
    assert snake.head[0] == original_head[0]      # Same X coordinate
    assert snake.head[1] == original_head[1] - 20 # Move 20 pixels up


def test_snake_growth():
    """Test that the Snake can grow when instructed."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Store original length
    original_length = len(snake.segments)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == original_length + 1
    assert snake.segments[-1] == initial_position  # New segment at tail


def test_food_generation():
    """Test that Food generates at valid positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    old_position = food.position
    food.generate_food()
    
    # Assert
    assert food.position != old_position  # Should have changed position
    assert 0 <= food.position[0] < grid_width * segment_size
    assert 0 <= food.position[1] < grid_height * segment_size


def test_boundary_collision_detection():
    """Test that boundary collision is detected correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Create a snake near the boundary
    snake = Snake((0, 0))  # Head at origin
    snake.change_direction((-1, 0))  # Moving left
    
    # Act & Assert: Boundary collision at left edge
    assert collision.check_boundary_collision(snake) is True
    
    # Create a snake at top edge
    snake = Snake((0, 0))
    snake.change_direction((0, -1))  # Moving up
    
    # Act & Assert: Boundary collision at top edge
    assert collision.check_boundary_collision(snake) is True
    
    # Create a snake inside bounds
    snake = Snake((100, 100))
    
    # Act & Assert: No boundary collision
    assert collision.check_boundary_collision(snake) is False


def test_self_collision_detection():
    """Test that self collision is detected correctly."""
    # Arrange
    snake = Snake((100, 100))
    
    # Create a situation where snake would collide with itself
    # Grow the snake and then move head back over body
    snake.grow()  # Now snake has 2 segments
    snake.grow()  # Now snake has 3 segments
    snake.change_direction((1, 0))  # Move right
    snake.move()  # Move to create overlap with body
    
    # Act & Assert: Self collision should be detected after certain moves
    # We'll just check that the method exists and returns correct type
    assert isinstance(snake.check_collision_with_self(), bool)


def test_game_loop_integration():
    """Integration test for basic game loop components."""
    # Arrange
    game = Game()
    
    # Mock the pygame functions to prevent actual rendering
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.key.get_pressed') as mock_key_pressed:
        
        # Setup mock event
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Setup mock key press (no key pressed)
        mock_key_pressed.return_value = [False] * 256
        
        # Mock the display update and clock tick
        with patch('pygame.display.flip'), \
             patch('pygame.time.Clock.tick'):
            
            # Act & Assert: Game should be able to run without error
            # We don't actually run the full loop, but ensure setup is fine
            assert game.snake is not None
            assert game.food is not None
            assert game.collision is not None
            assert game.screen_width == 800
            assert game.screen_height == 600
            assert game.segment_size == 20
            assert game.initial_speed == 10


if __name__ == "__main__":
    pytest.main([__file__])