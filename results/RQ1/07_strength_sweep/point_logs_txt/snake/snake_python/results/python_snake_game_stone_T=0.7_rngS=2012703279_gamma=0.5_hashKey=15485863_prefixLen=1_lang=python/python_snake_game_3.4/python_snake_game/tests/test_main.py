"""
Protocol-level test for the Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the Snake Game implementation.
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
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, grid_width, grid_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.grid_width == grid_width
    assert game.grid_height == grid_height
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert not game.running
    assert game.score == 0


def test_snake_movement():
    """Test that the Snake class can move correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    snake.move()
    
    # Assert
    assert snake.head == (120, 100)  # Should have moved right by segment_size


def test_snake_growth():
    """Test that the Snake class can grow correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_length = len(snake.body)
    snake.grow()
    
    # Assert
    assert len(snake.body) == original_length + 1
    assert snake.body[-1] == initial_position  # New segment at tail position


def test_food_generation():
    """Test that the Food class can generate food at valid positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    old_position = food.position
    food.generate_food()
    
    # Assert
    assert food.position != old_position
    assert 0 <= food.position[0] // segment_size < grid_width
    assert 0 <= food.position[1] // segment_size < grid_height


def test_collision_detection_with_food():
    """Test that Collision class correctly detects food collision."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Create snake at food position
    snake = Snake((40, 40), segment_size)
    food = Food(40, 30, segment_size)
    food.position = (40, 40)  # Match snake head position
    food.rect.x = 40
    food.rect.y = 40
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "food"


def test_collision_detection_with_wall():
    """Test that Collision class correctly detects wall collision."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Create snake with head at wall boundary
    snake = Snake((-20, 100), segment_size)  # Head outside left boundary
    
    # Create dummy food
    food = Food(40, 30, segment_size)
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "wall"


def test_collision_detection_with_self():
    """Test that Collision class correctly detects self collision."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Create snake with head overlapping body
    snake = Snake((100, 100), segment_size)
    snake._segments = [(100, 100), (80, 100)]  # Head overlapping with body
    snake.direction = (1, 0)
    
    # Create dummy food
    food = Food(40, 30, segment_size)
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "self"


def test_game_run_method_returns_quit_when_quitting():
    """Test that run_game returns 'quit' when pygame.QuitEvent occurs."""
    # Arrange
    game = Game()
    
    # Mock pygame events to immediately quit
    with patch('pygame.event.get') as mock_get:
        mock_event = MagicMock()
        mock_event.type = pygame.QUIT
        mock_get.return_value = [mock_event]
        
        # Mock pygame.init to avoid actual pygame initialization
        with patch('pygame.init'):
            # Mock the drawing and clock methods to avoid actual rendering
            with patch.object(game, '_draw'), \
                 patch.object(game, '_update'), \
                 patch.object(game.clock, 'tick'):
                
                # Act
                result = game.run_game()
                
                # Assert
                assert result == "quit"


def test_game_reset():
    """Test that reset_game correctly resets the game state."""
    # Arrange
    game = Game()
    
    # Modify game state
    game.score = 10
    game.snake.grow()
    
    # Act
    game.reset_game()
    
    # Assert
    assert game.score == 0
    assert len(game.snake.body) == 1  # Should reset to single segment
    assert game.running == False
    # The snake should be reset to center position
    expected_center = (
        game.grid_width // 2 * game.segment_size,
        game.grid_height // 2 * game.segment_size
    )
    assert game.snake.head == expected_center