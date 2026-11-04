"""
Protocol test for the Snake game.

This test file verifies the basic runtime wiring and one small core rule
of the Snake game implementation, ensuring the protocol compliance.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test basic runtime wiring by creating instances of all core components.
    
    This test ensures that all core modules can be imported and instantiated
    without errors, verifying the basic runtime setup.
    """
    # Test that all core classes can be instantiated
    game = Game()
    snake = Snake(initial_position=(100, 100))
    food = Food(grid_width=20, grid_height=15)
    collision = Collision(screen_width=800, screen_height=600)
    
    # Verify that instances were created successfully
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_core_rule_snake_movement():
    """
    Test one small core rule: snake movement logic.
    
    This test verifies that the snake can move in different directions
    and maintains proper segment positioning after movement.
    """
    # Create a snake at origin
    snake = Snake(initial_position=(0, 0), segment_size=20)
    
    # Test initial position
    assert snake.get_head_position() == (0, 0)
    assert len(snake.get_all_segments()) == 1
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.get_head_position() == (20, 0)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.get_head_position() == (20, 20)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.get_head_position() == (0, 20)
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.get_head_position() == (0, 0)


def test_core_rule_food_generation():
    """
    Test one small core rule: food generation logic.
    
    This test verifies that food can be generated and that it avoids
    overlapping with snake segments.
    """
    # Create a snake and some segments
    snake = Snake(initial_position=(0, 0), segment_size=20)
    snake_segments = [(0, 0), (20, 0), (40, 0)]
    
    # Create food
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    
    # Generate food, ensuring it doesn't overlap with snake
    food.generate_food(snake_segments)
    food_pos = food.get_position()
    
    # Verify food position is not overlapping with snake
    assert food_pos not in snake_segments
    
    # Verify food position is within grid boundaries
    grid_width = 20
    grid_height = 15
    assert 0 <= food_pos[0] < grid_width * 20
    assert 0 <= food_pos[1] < grid_height * 20


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection logic.
    
    This test verifies that collision detection works correctly for
    different scenarios including food, wall, and self-collision.
    """
    # Create collision detector
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Test with food collision
    result = collision.check_collision(
        snake_head=(40, 40),
        food_position=(40, 40),
        snake_segments=[(20, 40), (40, 40)]
    )
    assert result['with_food'] is True
    assert result['with_wall'] is False
    assert result['with_self'] is False
    
    # Test with wall collision
    result = collision.check_collision(
        snake_head=(-10, 40),
        food_position=(80, 80),
        snake_segments=[(20, 40), (40, 40)]
    )
    assert result['with_food'] is False
    assert result['with_wall'] is True
    assert result['with_self'] is False
    
    # Test with self collision
    result = collision.check_collision(
        snake_head=(40, 40),
        food_position=(80, 80),
        snake_segments=[(20, 40), (40, 40), (40, 40)]
    )
    assert result['with_food'] is False
    assert result['with_wall'] is False
    assert result['with_self'] is True


@patch('pygame.init')
@patch('pygame.quit')
@patch('pygame.event.get')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
def test_game_initialization(mock_clock, mock_display_mode, mock_event_get, 
                           mock_pygame_quit, mock_pygame_init):
    """
    Test that the game initializes correctly without actually running pygame.
    
    This is a more comprehensive integration test to ensure the Game class
    can be initialized properly with mocked pygame components.
    """
    # Mock pygame behaviors
    mock_event_get.return_value = [pygame.event.Event(pygame.QUIT)]
    mock_display_mode.return_value = None
    mock_clock.return_value = None
    
    # Initialize game
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    # Verify game components are initialized
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    assert hasattr(game, '_clock')
    
    # Verify snake was initialized correctly
    assert isinstance(game._snake, Snake)
    assert game._snake.get_head_position() == (400, 300)  # Center of screen
    
    # Verify food was initialized correctly
    assert isinstance(game._food, Food)
    assert hasattr(game._food, '_position')
    
    # Verify collision was initialized correctly
    assert isinstance(game._collision, Collision)
    assert game._collision._screen_width == 800
    assert game._collision._screen_height == 600
    assert game._collision._segment_size == 20