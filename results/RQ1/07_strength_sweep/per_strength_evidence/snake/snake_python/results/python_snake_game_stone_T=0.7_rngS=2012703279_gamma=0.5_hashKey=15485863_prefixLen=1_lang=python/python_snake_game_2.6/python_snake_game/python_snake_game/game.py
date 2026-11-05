"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game loop, input handling, and coordination
    between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 40, grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Game constants
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Game state
        self._snake = Snake((self._grid_width // 2 * segment_size,
                           self._grid_height // 2 * segment_size),
                          segment_size)
        self._food = Food(grid_width, grid_height, segment_size)
        self._collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state flags
        self._game_over = False
        self._score = 0
        
        # Pygame setup
        pygame.display.set_caption("Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
        # Colors
        self._black = (0, 0, 0)
        self._white = (255, 255, 255)
        self._green = (0, 255, 0)
        self._red = (255, 0, 0)
        
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if not self._game_over:
                    # Handle arrow key input for direction changes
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
        Update game state for one frame.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_head = self._snake.head
        snake_body = self._snake.body
        food_position = self._food.position
        
        # Check boundary collision
        if self._collision.check_boundary_collision(snake_head):
            self._game_over = True
            return
            
        # Check self collision
        if self._collision.check_self_collision(snake_head, snake_body):
            self._game_over = True
            return
            
        # Check food collision
        if self._collision.check_food_collision(snake_head, food_position):
            # Grow snake and generate new food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(snake_body)
    
    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        """
        # Fill screen with black
        self._screen.fill(self._black)
        
        if not self._game_over:
            # Draw snake
            for segment in self._snake.body:
                pygame.draw.rect(
                    self._screen,
                    self._green,
                    pygame.Rect(segment[0], segment[1], 
                               self._segment_size, self._segment_size)
                )
            
            # Draw food
            pygame.draw.rect(
                self._screen,
                self._red,
                pygame.Rect(self._food.position[0], self._food.position[1],
                           self._segment_size, self._segment_size)
            )
        else:
            # Display game over message
            font = pygame.font.Font(None, 74)
            text = font.render("Game Over", True, self._white)
            text_rect = text.get_rect(center=(self._screen_width//2, 
                                            self._screen_height//2-50))
            self._screen.blit(text, text_rect)
            
            score_text = font.render(f"Score: {self._score}", True, self._white)
            score_rect = score_text.get_rect(center=(self._screen_width//2, 
                                                   self._screen_height//2+50))
            self._screen.blit(score_text, score_rect)
            
            restart_text = font.render("Press SPACE to restart", True, self._white)
            restart_rect = restart_text.get_rect(center=(self._screen_width//2, 
                                                       self._screen_height//2+150))
            self._screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self._snake = Snake((self._grid_width // 2 * self._segment_size,
                           self._grid_height // 2 * self._segment_size),
                          self._segment_size)
        self._food = Food(self._grid_width, self._grid_height, 
                         self._segment_size)
        self._game_over = False
        self._score = 0
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handling events, updating
        game state, and rendering the display at the appropriate frame rate.
        """
        # Main game loop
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
            
            # Exit condition
            if self._game_over and not self._game_over:
                running = False