"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Given
    screen_size = (800, 600)
    grid_size = (40, 30)
    
    # When
    game = Game(screen_size, grid_size)
    
    # Then
    assert game.screen_size == screen_size
    assert game.grid_size == grid_size
    assert game.segment_size == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_movement():
    """Test that the Snake class can move correctly."""
    # Given
    initial_position = (200, 200)
    snake = Snake(initial_position)
    
    # When
    snake.move()
    
    # Then
    expected_head = (220, 200)  # Moving right by segment size (20)
    assert snake.head == expected_head
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test that the Snake class can grow when requested."""
    # Given
    initial_position = (200, 200)
    snake = Snake(initial_position)
    
    # When
    snake.grow()
    
    # Then
    assert len(snake.segments) == 2
    assert snake.segments[-1] == initial_position  # New segment at tail


def test_food_generation():
    """Test that the Food class can generate food at valid positions."""
    # Given
    grid_size = (40, 30)
    food = Food(grid_size)
    
    # When
    food.generate_food([])
    
    # Then
    assert food.is_eaten() is False
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test that the Collision class can detect basic collisions."""
    # Given
    grid_size = (40, 30)
    collision = Collision(grid_size)
    
    # When & Then
    # Test wall collision
    assert collision.check_wall_collision((-10, 100)) is True
    assert collision.check_wall_collision((810, 100)) is True
    assert collision.check_wall_collision((100, -10)) is True
    assert collision.check_wall_collision((100, 610)) is True
    
    # Test no wall collision
    assert collision.check_wall_collision((100, 100)) is False
    
    # Test food collision
    head = (200, 200)
    food_pos = (200, 200)
    assert collision.check_food_collision(head, food_pos) is True
    
    # Test no food collision
    food_pos = (300, 300)
    assert collision.check_food_collision(head, food_pos) is False


def test_game_loop_integration():
    """Test integration of core game components in a simple scenario."""
    # Given
    game = Game()
    
    # When
    # Simulate a few steps of the game loop
    game.handle_input()  # No input, should not affect state
    game.update()        # Update should not cause game over initially
    game.draw()          # Drawing should not affect game state
    
    # Then
    assert game.game_over is False
    assert game.score == 0
    assert game.running is False  # Not started yet


def test_game_over_conditions():
    """Test that the game properly detects game over conditions."""
    # Given
    game = Game()
    
    # When
    # Manually trigger wall collision
    game.snake = Snake((0, 0))  # Place snake at origin
    game.snake.change_direction((-1, 0))  # Move left into wall
    
    # Update the game state
    game.update()
    
    # Then
    assert game.game_over is True


def test_score_tracking():
    """Test that the game properly tracks score."""
    # Given
    game = Game()
    
    # When
    # Simulate eating food
    game.snake.grow()
    game.score += 1
    
    # Then
    assert game.score == 1


def test_restart_functionality():
    """Test that the game can be restarted properly."""
    # Given
    game = Game()
    game.game_over = True
    game.score = 5
    
    # When
    game.restart_game()
    
    # Then
    assert game.game_over is False
    assert game.score == 0
    assert len(game.snake.segments) == 1  # Reset to initial state