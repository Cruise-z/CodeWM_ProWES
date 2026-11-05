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


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Mock pygame to avoid initializing the display
    with patch('pygame.init'), patch('pygame.display.set_mode'), patch('pygame.time.Clock'):
        try:
            game = Game()
            assert game is not None
            assert isinstance(game, Game)
            assert hasattr(game, 'snake')
            assert isinstance(game.snake, Snake)
            assert hasattr(game, 'food')
            assert isinstance(game.food, Food)
            assert hasattr(game, 'collision')
            assert isinstance(game.collision, Collision)
        except Exception as e:
            pytest.fail(f"Runtime wiring test failed: {e}")


def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake at position (100, 100)
    snake = Snake(initial_position=(100, 100))
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)  # Should have moved 20 pixels right
    
    # Move the snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 120)  # Should have moved 20 pixels down


def test_core_rule_food_generation():
    """Test that food can be generated at valid positions."""
    # Create food and snake
    food = Food()
    snake = Snake(initial_position=(100, 100))
    
    # Mock screen dimensions
    screen_width = 800
    screen_height = 600
    
    # Generate food
    food.generate_food(screen_width, screen_height, snake.segments)
    
    # Verify food was generated
    assert not food.is_eaten()
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Verify food position is within bounds
    x, y = food.position
    assert 0 <= x < screen_width
    assert 0 <= y < screen_height


def test_core_rule_collision_detection():
    """Test basic collision detection functionality."""
    # Create snake and food
    snake = Snake(initial_position=(100, 100))
    food = Food()
    
    # Place food at snake's head position
    food.position = (100, 100)
    food._is_eaten = False
    
    # Test snake-food collision
    collision_result = Collision.check_snake_food_collision(snake, food)
    assert collision_result is True
    
    # Test boundary collision (snake at edge)
    snake_edge = Snake(initial_position=(-20, 100))  # Head at -20, which is outside screen
    boundary_collision = Collision.check_snake_boundary_collision(snake_edge, 800, 600)
    assert boundary_collision is True
    
    # Test self collision (snake with itself)
    snake_self = Snake(initial_position=(100, 100))
    snake_self.grow()  # Add a segment
    snake_self.move()  # Move to make head collide with segment
    self_collision = Collision.check_snake_self_collision(snake_self)
    assert self_collision is True


def test_game_loop_integration():
    """Test that the game can run a basic loop without crashing."""
    with patch('pygame.init'), patch('pygame.display.set_mode'), patch('pygame.time.Clock'):
        with patch('pygame.event.get') as mock_event_get, \
             patch('pygame.key.get_pressed') as mock_key_pressed, \
             patch('pygame.display.flip'), \
             patch('pygame.time.Clock.tick'):
            
            # Setup mock events
            mock_event_get.return_value = [
                pygame.event.Event(pygame.QUIT),
            ]
            
            # Setup mock key pressed
            mock_key_pressed.return_value = MagicMock()
            
            # Create and run game
            game = Game()
            
            # Mock the render method to avoid display issues
            with patch.object(game, 'render'):
                result = game.run_game()
                
                # Verify result
                assert result in ["quit", "game_over"]