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
    initial_position = (200, 200)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    snake.move()
    
    # Assert
    assert snake.head == (220, 200)  # Should have moved right by segment_size


def test_snake_growth():
    """Test that the Snake class can grow correctly."""
    # Arrange
    initial_position = (200, 200)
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
    
    # Create a snake at the same position as food
    snake = Snake((40, 40), segment_size)
    food = Food(40, 30, segment_size)
    food.position = (40, 40)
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
    
    # Create a snake that would hit the wall
    snake = Snake((-20, 100), segment_size)  # Head positioned outside left boundary
    
    # Create food that won't interfere
    food = Food(40, 30, segment_size)
    food.position = (200, 200)
    food.rect.x = 200
    food.rect.y = 200
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "wall"


def test_collision_detection_with_self():
    """Test that Collision class correctly detects self-collision."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Create a snake with a self-collision (head collides with body)
    snake = Snake((100, 100), segment_size)
    snake._segments = [(100, 100), (80, 100)]  # Head and body in same position
    snake.direction = (1, 0)
    snake.move()  # Move to cause head to overlap with body
    
    # Create food that won't interfere
    food = Food(40, 30, segment_size)
    food.position = (200, 200)
    food.rect.x = 200
    food.rect.y = 200
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "self"


def test_game_run_method_returns_quit():
    """Test that the game run method returns 'quit' when window is closed."""
    # Arrange
    game = Game()
    
    # Mock pygame.quit to prevent actual quitting during test
    with patch('pygame.quit') as mock_quit:
        # Mock the pygame.event.get to return a QUIT event immediately
        with patch('pygame.event.get') as mock_event_get:
            mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
            
            # Mock the pygame.display.set_mode to avoid actual screen creation
            with patch('pygame.display.set_mode') as mock_display_mode:
                mock_display_mode.return_value = MagicMock()
                
                # Mock the pygame.time.Clock to avoid actual timing
                with patch('pygame.time.Clock') as mock_clock_class:
                    mock_clock = MagicMock()
                    mock_clock_class.return_value = mock_clock
                    
                    # Mock the pygame.display.flip to avoid actual screen updates
                    with patch('pygame.display.flip') as mock_flip:
                        # Mock the pygame.font.Font to avoid actual font loading
                        with patch('pygame.font.Font') as mock_font:
                            mock_font.return_value = MagicMock()
                            
                            # Mock the pygame.draw.rect to avoid actual drawing
                            with patch('pygame.draw.rect') as mock_draw_rect:
                                # Mock the screen.blit to avoid actual blitting
                                with patch('pygame.Surface.blit') as mock_blit:
                                    # Mock the screen.fill to avoid actual filling
                                    with patch('pygame.Surface.fill') as mock_fill:
                                        # Mock the snake and food methods to avoid actual logic
                                        with patch.object(game.snake, 'move') as mock_move:
                                            with patch.object(game.snake, 'get_rect') as mock_get_rect:
                                                with patch.object(game.food, 'get_rect') as mock_food_get_rect:
                                                    # Mock the rect objects to prevent actual pygame usage
                                                    mock_get_rect.return_value = MagicMock()
                                                    mock_food_get_rect.return_value = MagicMock()
                                                    
                                                    # Mock the collision check to return no collision
                                                    with patch.object(game.collision, 'check_collision') as mock_collision:
                                                        mock_collision.return_value = "none"
                                                        
                                                        # Act
                                                        result = game.run_game()
                                                        
                                                        # Assert
                                                        assert result == "quit"
                                                        mock_quit.assert_called_once()
                                                        mock_move.assert_called_once()
                                                        mock_collision.assert_called_once()


def test_game_reset():
    """Test that the game can be reset to its initial state."""
    # Arrange
    game = Game()
    
    # Modify some game state
    game.score = 10
    game.snake._segments = [(100, 100), (80, 100), (60, 100)]
    
    # Act
    game.reset_game()
    
    # Assert
    assert game.score == 0
    assert game.snake.head == (200, 150)  # Default center position
    assert len(game.snake.body) == 1  # Should only have one segment
    assert not game.running