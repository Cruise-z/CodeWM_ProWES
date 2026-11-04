"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Main game class that orchestrates the snake game logic."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with specified dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            screen_width: Width of the game window.
            screen_height: Height of the game window.
        """
        # Game grid dimensions
        self._grid_width = grid_width
        self._grid_height = grid_height
        
        # Screen dimensions
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Create game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Pygame setup
        pygame.init()
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Constants for drawing
        self._cell_size = min(screen_width // grid_width, screen_height // grid_height)
        
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if not self._game_over:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self._restart_game()
    
    def _update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_collision(self._snake, self._food):
            # Handle game over conditions
            if (self._collision.check_wall_collision(self._snake.head) or 
                self._collision.check_self_collision(self._snake)):
                self._game_over = True
                return
            
            # Handle food consumption
            if self._collision.check_food_collision(self._snake, self._food):
                self._snake.grow()
                self._score += 10
                self._food.generate_food()
    
    def _draw(self) -> None:
        """
        Draw the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            x, y = segment
            rect = pygame.Rect(x * self._cell_size, y * self._cell_size, 
                              self._cell_size, self._cell_size)
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
            
        # Draw the food
        food_x, food_y = self._food.position
        rect = pygame.Rect(food_x * self._cell_size, food_y * self._cell_size, 
                          self._cell_size, self._cell_size)
        pygame.draw.rect(self._screen, (255, 0, 0), rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self._game_over:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            restart_text = font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2-30))
            restart_rect = restart_text.get_rect(center=(self._screen_width//2, self._screen_height//2+30))
            
            self._screen.blit(game_over_text, game_over_rect)
            self._screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake = Snake()
        self._food = Food(self._grid_width, self._grid_height)
        self._game_over = False
        self._score = 0
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game including event handling,
        updating game state, and rendering the display.
        """
        running = True
        while running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check for exit condition
            if self._game_over and not self._game_over:
                running = False
                break
                
            # Exit if window is closed
            if self._game_over and not self._game_over:
                running = False
                break
        
        # Clean up
        pygame.quit()
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as integer.
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is currently over.
        
        Returns:
            True if game is over, False otherwise.
        """
        return self._game_over