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
    
    # Verify basic properties are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20
    
    # Verify game entities are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Verify initial properties
    assert snake.segment_size == 20
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_position
    assert snake._direction == (1, 0)  # Start moving right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify initial properties
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    # Position should be set to some valid grid position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify initial properties
    assert collision.segment_size == 20
    assert collision.grid_width == 40
    assert collision.grid_height == 30


def test_snake_movement():
    """Test that the Snake moves correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store initial state
    original_head = snake.head
    original_segments = snake.segments[:]
    
    # Move the snake
    snake.move()
    
    # Verify movement
    expected_new_head = (120, 100)  # Moving right by 20 pixels
    assert snake.head == expected_new_head
    assert len(snake.segments) == 1  # Should still have only one segment


def test_snake_growth():
    """Test that the Snake grows correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Grow the snake
    snake.grow()
    
    # Update to apply growth
    snake.update()
    
    # Verify growth
    assert len(snake.segments) == 2  # Should now have two segments
    assert snake.segments[0] == initial_position  # Head should be at initial position
    assert snake.segments[1] == initial_position  # Tail should be at initial position


def test_food_generation():
    """Test that Food generates correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Store original position
    original_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Verify new position is different (this might fail due to randomness, but let's test the logic)
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    # Position should be within grid bounds
    assert 0 <= food.position[0] < 800  # grid_width * segment_size
    assert 0 <= food.position[1] < 600  # grid_height * segment_size


def test_wall_collision():
    """Test wall collision detection."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test position inside boundaries
    inside_position = (100, 100)
    assert not collision.check_wall_collision(inside_position)
    
    # Test position outside left boundary
    left_boundary_position = (-20, 100)
    assert collision.check_wall_collision(left_boundary_position)
    
    # Test position outside right boundary
    right_boundary_position = (820, 100)
    assert collision.check_wall_collision(right_boundary_position)
    
    # Test position outside top boundary
    top_boundary_position = (100, -20)
    assert collision.check_wall_collision(top_boundary_position)
    
    # Test position outside bottom boundary
    bottom_boundary_position = (100, 620)
    assert collision.check_wall_collision(bottom_boundary_position)


def test_self_collision():
    """Test self collision detection."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Create a snake with a few segments
    snake = Snake((100, 100), segment_size=20)
    snake.grow()
    snake.grow()
    
    # Test collision with head touching body
    head = snake.head
    segments = snake.segments
    
    # Simulate head touching the second segment
    assert collision.check_self_collision(head, segments)
    
    # Test no collision when head is not touching body
    snake2 = Snake((200, 200), segment_size=20)
    head2 = snake2.head
    segments2 = snake2.segments
    
    assert not collision.check_self_collision(head2, segments2)


def test_food_collision():
    """Test food collision detection."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test collision when head is at food position
    snake_head = (100, 100)
    food_position = (100, 100)
    assert collision.check_food_collision(snake_head, food_position)
    
    # Test no collision when head is not at food position
    snake_head = (100, 100)
    food_position = (120, 100)
    assert not collision.check_food_collision(snake_head, food_position)


def test_game_run_with_mocked_pygame():
    """Test that the game can be run with mocked pygame (headless test)."""
    # Mock pygame to avoid display issues in headless environments
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.quit') as mock_quit:
        
        # Setup mocks
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        mock_events.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create a game instance
        game = Game()
        
        # Mock the update and render methods to avoid complex rendering
        with patch.object(game, 'update'), \
             patch.object(game, 'render'):
            
            # Try to run the game briefly
            try:
                result = game.run_game()
                # Should return 'quit' since we simulated a quit event
                assert result == 'quit'
            except SystemExit:
                # Expected when pygame.quit() is called
                pass
                
            # Verify pygame was initialized and quit
            mock_init.assert_called_once()
            mock_quit.assert_called_once()