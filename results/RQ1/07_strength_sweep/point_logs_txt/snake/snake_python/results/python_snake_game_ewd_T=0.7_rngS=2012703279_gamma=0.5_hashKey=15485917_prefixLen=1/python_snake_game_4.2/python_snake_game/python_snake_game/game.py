"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game loop and state management."""
    
    def __init__(self, 
                 screen_width: int = 800, 
                 screen_height: int = 600, 
                 grid_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and grid size.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
            grid_size: Size of the grid cells (default: 20)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game state
        self._snake = Snake((screen_width // 2, screen_height // 2))
        self._food = Food(screen_width, screen_height, grid_size)
        self._game_over = False
        self._score = 0
        
        # Clock for controlling frame rate
        self._clock = pygame.time.Clock()
        
        # Font for displaying score
        self._font = pygame.font.Font(None, 36)
    
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if not self._game_over:
                    # Handle arrow key input for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                else:
                    # Restart game if space is pressed after game over
                    if event.key == pygame.K_SPACE:
                        self._restart_game()
    
    def _update(self) -> None:
        """
        Update game state including snake movement and collision detection.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head_position = self._snake.head
        snake_body = self._snake.body
        
        # Check wall collision
        if Collision.check_collision_with_walls(
            head_position, 
            self._screen_width, 
            self._screen_height, 
            self._grid_size
        ):
            self._game_over = True
            return
            
        # Check self collision
        if Collision.check_collision_with_self(snake_body):
            self._game_over = True
            return
            
        # Check food collision
        if Collision.check_collision_with_food(
            head_position, 
            self._food.position
        ):
            # Grow snake and increase score
            self._snake.grow()
            self._score += 10
            
            # Generate new food
            self._food.generate_food(snake_body)
    
    def _draw(self) -> None:
        """
        Draw all game elements on the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._grid_size, self._grid_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 
                       self._grid_size, self._grid_size)
        )
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_text = self._font.render("Game Over! Press SPACE to restart", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()
    
    def _restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self._snake = Snake((self._screen_width // 2, self._screen_height // 2))
        self._food = Food(self._screen_width, self._screen_height, self._grid_size)
        self._game_over = False
        self._score = 0
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game status ("running" or "ended")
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
            
            # Check if user wants to quit
            if self._game_over and not self._game_over:
                # This condition is just for clarity, the actual exit happens above
                pass
                
        return "ended"