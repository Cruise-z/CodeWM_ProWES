"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that manages the game lifecycle and interactions.
    
    This class handles the game loop, user input, updates the game state,
    and determines when the game should end.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the game with default settings.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            initial_snake_position: The starting position of the snake
        """
        self._grid_size = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._score = 0
        self._game_over = False
        
        # Initialize pygame components
        pygame.init()
        self._screen = pygame.display.set_mode((grid_size[0] * 20, grid_size[1] * 20))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method continuously processes events, updates the game state,
        and renders the game until the player quits or loses.
        """
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)
        
        # Clean up
        pygame.quit()
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to control the snake.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -10))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 10))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-10, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((10, 0))
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if Collision.check_collision(self._snake, self._food, self._grid_size):
            self._game_over = True
            return
        
        # Check if snake ate the food
        if Collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score onto the display surface.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0), 
                pygame.Rect(segment[0], segment[1], 20, 20)
            )
        
        # Draw the food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen, 
            (255, 0, 0), 
            pygame.Rect(food_pos[0], food_pos[1], 20, 20)
        )
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()