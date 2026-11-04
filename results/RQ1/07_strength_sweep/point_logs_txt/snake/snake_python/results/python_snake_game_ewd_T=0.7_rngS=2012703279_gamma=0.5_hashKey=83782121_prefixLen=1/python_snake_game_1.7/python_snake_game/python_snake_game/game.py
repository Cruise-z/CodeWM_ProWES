"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that manages the game lifecycle and orchestration.
    
    This class handles the main game loop, user input, and coordination
    between game components like the snake, food, and collision detection.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 cell_size: int = 20, window_size: Tuple[int, int] = (400, 400)):
        """
        Initialize a new Game instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            cell_size: The size of each grid cell in pixels
            window_size: The size of the game window (width, height)
        """
        # Game configuration
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._window_size = window_size
        
        # Game state
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision()
        
        # Game status
        self._game_over = False
        self._score = 0
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode(window_size)
        self._clock = pygame.time.Clock()
        
        # Font for score display
        self._font = pygame.font.Font(None, 36)
    
    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        This method processes keyboard events to change the snake's direction
        while preventing 180-degree turns.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        food collection, and game over conditions.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for wall collisions
        if self._collision.check_wall_collision(self._snake, self._grid_size):
            self._game_over = True
            return
            
        # Check for self collisions
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            return
            
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._score += 10
            self._food.generate_food(self._snake.segments)
    
    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        
        This method renders the snake, food, and score onto the game window.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling input,
        updating game state, and rendering the display until the game ends.
        """
        running = True
        while running and not self._game_over:
            self._handle_input()
            self._update_game_state()
            self._draw_game()
            self._clock.tick(10)  # Control game speed
            
        # Display game over message
        if self._game_over:
            game_over_text = self._font.render("Game Over! Press ESC to exit.", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._window_size[0]//2, self._window_size[1]//2))
            self._screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait for ESC key press to exit
            waiting_for_exit = True
            while waiting_for_exit:
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        waiting_for_exit = False
                        running = False
                    elif event.type == pygame.KEYDOWN:
                        if event.key == pygame.K_ESCAPE:
                            waiting_for_exit = False
                            running = False
        
        # Clean up
        pygame.quit()
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score as an integer
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game has ended, False otherwise
        """
        return self._game_over