"""
Protocol test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the main modules without requiring a graphical environment.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_grid_size')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    assert hasattr(game, '_clock')
    assert hasattr(game, '_font')


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 3)
    
    assert snake is not None
    assert snake.head == initial_pos
    assert len(snake.body) == 3
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(800, 600, 20)
    
    assert food is not None
    assert hasattr(food, '_screen_width')
    assert hasattr(food, '_screen_height')
    assert hasattr(food, '_grid_size')
    assert hasattr(food, '_position')


def test_collision_detection():
    """Test the collision detection methods."""
    collision = Collision()
    
    # Test food collision
    head_pos = (100, 100)
    food_pos = (100, 100)
    assert collision.check_collision_with_food(head_pos, food_pos) is True
    
    food_pos = (120, 120)
    assert collision.check_collision_with_food(head_pos, food_pos) is False
    
    # Test wall collision
    screen_width = 800
    screen_height = 600
    grid_size = 20
    
    head_pos = (0, 0)
    assert collision.check_collision_with_walls(head_pos, screen_width, screen_height, grid_size) is False
    
    head_pos = (-10, 0)
    assert collision.check_collision_with_walls(head_pos, screen_width, screen_height, grid_size) is True
    
    head_pos = (800, 0)
    assert collision.check_collision_with_walls(head_pos, screen_width, screen_height, grid_size) is True
    
    head_pos = (0, 600)
    assert collision.check_collision_with_walls(head_pos, screen_width, screen_height, grid_size) is True
    
    # Test self collision
    body = [(100, 100), (120, 100), (140, 100)]
    assert collision.check_collision_with_self(body) is False
    
    body = [(100, 100), (120, 100), (100, 100)]
    assert collision.check_collision_with_self(body) is True


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake((100, 100), 3)
    
    # Initial state
    assert snake.head == (100, 100)
    assert len(snake.body) == 3
    
    # Move snake right
    snake.move()
    expected_head = (120, 100)  # 100 + 20 (grid size)
    assert snake.head == expected_head
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    expected_head = (120, 80)  # 100 - 20
    assert snake.head == expected_head


def test_snake_growth():
    """Test snake growth logic."""
    snake = Snake((100, 100), 3)
    
    # Initial length
    assert len(snake.body) == 3
    
    # Grow snake
    snake.grow()
    assert len(snake.body) == 4
    
    # Grow again
    snake.grow()
    assert len(snake.body) == 5


def test_food_generation():
    """Test food generation logic."""
    food = Food(800, 600, 20)
    snake_body = [(100, 100), (120, 100), (140, 100)]
    
    # Generate food at a position not occupied by snake
    food.generate_food(snake_body)
    assert food.position not in snake_body
    
    # Ensure it's within bounds
    assert 0 <= food.position[0] < 800
    assert 0 <= food.position[1] < 600


def test_basic_runtime_wiring():
    """Test that the basic runtime components can be imported and instantiated."""
    # This test verifies that all modules can be imported and used
    try:
        # Test importing all modules
        from python_snake_game import Game, Snake, Food, Collision
        
        # Test instantiation
        game = Game()
        snake = Snake((100, 100), 3)
        food = Food(800, 600, 20)
        collision = Collision()
        
        # Verify they're instances of their respective classes
        assert isinstance(game, Game)
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
        # Test basic functionality
        assert snake.head == (100, 100)
        assert food.position is not None
        assert collision is not None
        
    except ImportError as e:
        pytest.fail(f"Failed to import modules: {e}")
    except Exception as e:
        pytest.fail(f"Unexpected error during runtime wiring test: {e}")


def test_core_rule_integration():
    """Test integration of core game rules through a simple simulation."""
    # Mock pygame to avoid initializing graphics
    with patch('pygame.init'), patch('pygame.display.set_mode'), patch('pygame.time.Clock'):
        game = Game()
        
        # Test basic game loop steps
        original_snake_body = game._snake.body.copy()
        original_food_position = game._food.position
        
        # Simulate one update
        game._update()
        
        # Check that snake moved (body changed)
        assert game._snake.body != original_snake_body
        
        # Check that food position is unchanged unless eaten
        # (Since we don't know the exact positions, we just verify it's still there)
        assert game._food.position is not None
        
        # Check that game isn't over initially
        assert game._game_over is False
        assert game._score == 0