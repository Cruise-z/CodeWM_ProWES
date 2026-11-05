"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pygame

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.running is False
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify pygame is initialized
    assert pygame.display.get_init() is True


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move snake right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify snake moved correctly
    assert snake.head == (120, 100)
    assert len(snake.segments) == 1  # No growth yet
    
    # Move snake down
    snake.change_direction("DOWN")
    snake.move()
    
    # Verify snake moved correctly
    assert snake.head == (120, 120)
    assert len(snake.segments) == 1


def test_food_generation():
    """Test food generation functionality."""
    # Create food instance
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Generate food and verify it's placed somewhere valid
    food.generate_food()
    
    # Verify food position is within bounds
    pos = food.get_position()
    assert 0 <= pos[0] < 800  # grid_width * segment_size
    assert 0 <= pos[1] < 600  # grid_height * segment_size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create game components
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(segment_size=20)
    food.position = (100, 100)  # Place food where snake head is
    
    # Test food collision
    assert collision.check_food_collision(snake, food) is True
    
    # Test wall collision (snake at boundary)
    snake_wall = Snake(initial_position=(-10, 100), segment_size=20)
    assert collision.check_wall_collision(snake_wall) is True
    
    # Test self collision (snake with itself)
    snake_self = Snake(initial_position=(100, 100), segment_size=20)
    snake_self.grow()  # Make snake longer
    snake_self.move()  # Move so head touches body
    assert collision.check_self_collision(snake_self) is True


def test_game_loop_integration():
    """Test integration of core components in a minimal game loop scenario."""
    # Mock pygame functions to avoid actual display initialization
    with patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.display.flip') as mock_flip, \
         patch('pygame.event.get') as mock_get, \
         patch('pygame.font.Font') as mock_font:
        
        # Setup mocks
        mock_screen = MagicMock()
        mock_set_mode.return_value = mock_screen
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        mock_font.return_value = MagicMock()
        
        # Setup event queue to simulate quit event
        mock_event = MagicMock()
        mock_event.type = pygame.QUIT
        mock_get.return_value = [mock_event]
        
        # Create game
        game = Game()
        
        # Call run_game (this should exit quickly due to mocked events)
        result = game.run_game()
        
        # Verify expected behavior
        assert result == "game_over"  # Should return game_over since we quit
        assert game.running is False  # Game should be stopped


def test_runtime_wiring():
    """Test that the runtime entry point can be imported and initialized."""
    # This test ensures that the basic import and initialization works
    # as expected in the runtime environment
    
    # Import the main module (this is what would be run)
    import Main
    
    # Verify the main function exists and is callable
    assert hasattr(Main, 'main')
    assert callable(getattr(Main, 'main'))
    
    # Verify that the game can be instantiated without errors
    game = Game()
    assert isinstance(game, Game)
    
    # Verify that all required components are accessible
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'running')
    assert hasattr(game, 'score')