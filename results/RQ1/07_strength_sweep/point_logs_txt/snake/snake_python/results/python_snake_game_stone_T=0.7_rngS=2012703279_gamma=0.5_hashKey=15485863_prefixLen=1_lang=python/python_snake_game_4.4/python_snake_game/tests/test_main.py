"""
Protocol-level test for the Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the Snake Game implementation, ensuring that the fundamental components
work together as expected.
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
    window_width = 800
    window_height = 600
    grid_width = 800
    grid_height = 600
    segment_size = 20
    
    # Act
    game = Game(window_width, window_height, grid_width, grid_height, segment_size)
    
    # Assert
    assert game.window_width == window_width
    assert game.window_height == window_height
    assert game.grid_width == grid_width
    assert game.grid_height == grid_height
    assert game.segment_size == segment_size
    assert game.running is False
    assert game.score == 0
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test that the Snake class can move in all directions."""
    # Arrange
    initial_position = (200, 200)
    snake = Snake(initial_position, 20)
    
    # Act & Assert: Test moving right
    snake.change_direction("RIGHT")
    snake.move()
    assert snake.get_head_position() == (220, 200)
    
    # Act & Assert: Test moving down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.get_head_position() == (220, 220)
    
    # Act & Assert: Test moving left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.get_head_position() == (200, 220)
    
    # Act & Assert: Test moving up
    snake.change_direction("UP")
    snake.move()
    assert snake.get_head_position() == (200, 200)


def test_food_generation():
    """Test that Food class can generate food positions."""
    # Arrange
    grid_width = 800
    grid_height = 600
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert old_position != new_position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert isinstance(new_position[0], int)
    assert isinstance(new_position[1], int)
    assert 0 <= new_position[0] < grid_width
    assert 0 <= new_position[1] < grid_height
    assert new_position[0] % segment_size == 0
    assert new_position[1] % segment_size == 0


def test_collision_detection():
    """Test that Collision class can detect collisions."""
    # Arrange
    grid_width = 800
    grid_height = 600
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Create a snake at position (200, 200)
    snake = Snake((200, 200), segment_size)
    
    # Create food at the same position as snake head
    food = Food(grid_width, grid_height, segment_size)
    food.position = (200, 200)
    
    # Act & Assert: Test snake-food collision
    assert collision.check_snake_food_collision(snake, food) is True
    
    # Create food at different position
    food.position = (300, 300)
    
    # Act & Assert: Test snake-food collision (should be False)
    assert collision.check_snake_food_collision(snake, food) is False
    
    # Create snake near boundary
    boundary_snake = Snake((0, 200), segment_size)
    
    # Act & Assert: Test boundary collision (left boundary)
    assert collision.check_boundary_collision(boundary_snake) is True
    
    # Create snake inside grid
    inside_snake = Snake((100, 100), segment_size)
    
    # Act & Assert: Test boundary collision (should be False)
    assert collision.check_boundary_collision(inside_snake) is False
    
    # Create snake with self collision
    self_collision_snake = Snake((100, 100), segment_size)
    self_collision_snake.segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    
    # Act & Assert: Test self collision
    assert collision.check_self_collision(self_collision_snake) is True


def test_game_run_without_pygame():
    """Test that Game.run_game() returns correct values without pygame initialization."""
    # Arrange
    game = Game()
    
    # Mock pygame functions to avoid actual pygame initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.quit') as mock_quit, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.display.flip') as mock_flip, \
         patch('pygame.display.set_mode') as mock_set_mode:
        
        # Setup mocks
        mock_init.return_value = None
        mock_clock.return_value = MagicMock()
        mock_events.return_value = [MagicMock(type=pygame.QUIT)]
        mock_set_mode.return_value = MagicMock()
        
        # Act
        result = game.run_game()
        
        # Assert
        assert result == "game_over"
        mock_init.assert_called_once()
        mock_quit.assert_called_once()
        mock_events.assert_called_once()
        mock_flip.assert_not_called()  # Should not be called due to immediate quit
        mock_set_mode.assert_called_once_with((800, 600))


def test_game_score_increment():
    """Test that game score increments when food is eaten."""
    # Arrange
    game = Game()
    
    # Mock the necessary pygame functions
    with patch('pygame.init'), \
         patch('pygame.quit'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.display.flip'), \
         patch('pygame.display.set_mode'):
        
        # Mock event to immediately quit
        mock_events.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Mock snake and food to create collision scenario
        game.snake = Snake((100, 100), 20)
        game.food = Food(800, 600, 20)
        game.food.position = (100, 100)  # Same position as snake
        
        # Mock collision to return True for food collision
        with patch.object(game.collision, 'check_snake_food_collision', return_value=True):
            with patch.object(game.collision, 'check_boundary_collision', return_value=False):
                with patch.object(game.collision, 'check_self_collision', return_value=False):
                    # Act
                    result = game.run_game()
                    
                    # Assert
                    assert game.score == 10
                    assert result == "game_over"