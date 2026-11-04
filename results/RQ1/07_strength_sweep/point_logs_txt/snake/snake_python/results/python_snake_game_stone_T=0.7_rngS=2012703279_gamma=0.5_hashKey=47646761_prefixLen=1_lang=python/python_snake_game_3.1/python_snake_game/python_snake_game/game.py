"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, and game state management.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class manages the game lifecycle, including initializing game objects,
    handling user input, updating game state, and rendering the game.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the game with specified board dimensions.
        
        Args:
            board_width: Width of the game board in pixels
            board_height: Height of the game board in pixels
        """
        self._board_width = board_width
        self._board_height = board_height
        self._snake = Snake()
        self._food = Food(board_width, board_height)
        self._collision = Collision(board_width, board_height)
        self._game_running = False
        self._score = 0

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and handles game events
        until the game ends.
        
        Returns:
            str: Game status message indicating the outcome
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        screen = pygame.display.set_mode((self._board_width, self._board_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Game loop
        self._game_running = True
        while self._game_running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key presses
                    if event.key == pygame.K_UP:
                        self._snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction("RIGHT")
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        return f"Game Over! Final Score: {self._score}"

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = self._collision.check_collision(self._snake, self._food)
        
        # Handle collisions
        if collision_type == "BOUNDARY" or collision_type == "SELF":
            self._game_running = False
        elif collision_type == "FOOD":
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 10, 10)
            )
        
        # Draw the food
        food_pos = self._food.position
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], 10, 10)
        )
        
        # Update the display
        pygame.display.flip()