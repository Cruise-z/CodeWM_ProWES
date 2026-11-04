"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import sys
from unittest.mock import patch, MagicMock

# Import the modules that should be tested
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the main entry point can be imported and executed without errors.
    
    This test ensures the basic runtime wiring works correctly.
    """
    # Mock pygame to avoid actual initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):
        
        # Create a game instance
        game = Game()
        
        # Verify that the game object was created successfully
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_score')


def test_core_rule_food_generation():
    """
    Test that food generation works correctly.
    
    This test focuses on one small core rule: food position generation.
    """
    # Create a food instance with specific grid dimensions
    grid_width, grid_height = 10, 10
    food = Food(grid_width, grid_height)
    
    # Verify that food was initialized with correct properties
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')
    
    # Verify that the initial position is within bounds
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < grid_width
    assert 0 <= pos[1] < grid_height
    
    # Test that generate_food creates a valid position
    original_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # Position should have changed
    assert new_pos != original_pos
    
    # New position should still be within bounds
    assert 0 <= new_pos[0] < grid_width
    assert 0 <= new_pos[1] < grid_height


def test_core_rule_snake_movement():
    """
    Test that snake movement works correctly.
    
    This test focuses on one small core rule: snake movement logic.
    """
    # Create a snake with a known initial position
    initial_segments = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_segments)
    
    # Verify initial state
    assert snake is not None
    assert snake.segments == initial_segments
    assert snake.head == (5, 5)
    
    # Move the snake
    snake.move()
    
    # Verify that the snake moved correctly
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments
    assert snake.head == (6, 5)


def test_core_rule_collision_detection():
    """
    Test that collision detection works correctly.
    
    This test focuses on one small core rule: collision checking logic.
    """
    # Create a snake and food
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    food = Food(10, 10, (5, 5))  # Food at snake's head position
    
    # Test food collision (should be True)
    assert Collision.check_food_collision(snake, food) == True
    
    # Test wall collision (should be False initially)
    assert Collision.check_wall_collision(snake, 10, 10) == False
    
    # Test self collision (should be False initially)
    assert Collision.check_self_collision(snake) == False
    
    # Change snake position to create a self collision
    snake._segments = [(5, 5), (5, 5), (4, 5)]  # Head collides with itself
    assert Collision.check_self_collision(snake) == True


def test_game_initialization():
    """
    Test that the game initializes correctly with default parameters.
    """
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):
        
        # Test default initialization
        game = Game()
        assert game._grid_width == 20
        assert game._grid_height == 15
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert game._game_over == False
        assert game._score == 0


def test_game_properties():
    """
    Test that game properties work correctly.
    """
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):
        
        game = Game()
        
        # Test score property
        assert game.score == 0
        
        # Test game_over property
        assert game.game_over == False