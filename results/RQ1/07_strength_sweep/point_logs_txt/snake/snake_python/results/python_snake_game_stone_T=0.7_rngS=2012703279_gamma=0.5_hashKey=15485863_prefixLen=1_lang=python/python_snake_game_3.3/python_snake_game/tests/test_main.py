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
    snake._segments = [(100, 100), (80, 100)]  # Head overlapping first body segment
    snake.direction = (1, 0)
    
    # Create dummy food
    food = Food(40, 30, segment_size)
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "self"


def test_game_run_method_returns_quit():
    """Test that game.run_game() returns 'quit' when window is closed."""
    # Arrange
    game = Game()
    
    # Mock pygame.quit to prevent actual quit
    with patch('pygame.quit') as mock_quit:
        # Mock the pygame.event.get to return a QUIT event immediately
        with patch('pygame.event.get') as mock_event_get:
            mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
            
            # Mock pygame.init to prevent actual init
            with patch('pygame.init'):
                # Mock clock.tick to prevent actual delay
                with patch.object(game, 'clock') as mock_clock:
                    # Act
                    result = game.run_game()
                    
                    # Assert
                    assert result == "quit"
                    mock_quit.assert_called_once()


def test_game_update_handles_food_collision():
    """Test that game._update correctly handles food collision."""
    # Arrange
    game = Game()
    
    # Mock collision check to return "food"
    with patch.object(game.collision, 'check_collision', return_value="food"):
        # Mock snake.grow and food.generate_food
        with patch.object(game.snake, 'grow') as mock_grow:
            with patch.object(game.food, 'generate_food') as mock_generate_food:
                # Act
                game._update()
                
                # Assert
                mock_grow.assert_called_once()
                mock_generate_food.assert_called_once()
                assert game.score == 1


def test_game_update_handles_wall_collision():
    """Test that game._update correctly handles wall collision."""
    # Arrange
    game = Game()
    
    # Mock collision check to return "wall"
    with patch.object(game.collision, 'check_collision', return_value="wall"):
        # Act
        game._update()
        
        # Assert
        assert not game.running


def test_game_update_handles_self_collision():
    """Test that game._update correctly handles self collision."""
    # Arrange
    game = Game()
    
    # Mock collision check to return "self"
    with patch.object(game.collision, 'check_collision', return_value="self"):
        # Act
        game._update()
        
        # Assert
        assert not game.running


def test_game_reset():
    """Test that game.reset_game() correctly resets the game state."""
    # Arrange
    game = Game()
    game.score = 5
    
    # Mock snake.reset and food.reset
    with patch.object(game.snake, 'reset') as mock_snake_reset:
        with patch.object(game.food, 'reset') as mock_food_reset:
            # Act
            game.reset_game()
            
            # Assert
            mock_snake_reset.assert_called_once()
            mock_food_reset.assert_called_once()
            assert game.score == 0
            assert not game.running