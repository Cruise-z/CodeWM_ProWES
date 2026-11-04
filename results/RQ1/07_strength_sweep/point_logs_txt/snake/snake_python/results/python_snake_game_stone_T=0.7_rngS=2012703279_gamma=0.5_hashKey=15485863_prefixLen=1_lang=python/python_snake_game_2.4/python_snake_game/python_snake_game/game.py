"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class handles the game loop, input processing, and coordination
    between game entities.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Number of grid segments horizontally
            grid_height: Number of grid segments vertically
            segment_size: Size of each grid segment in pixels
            initial_speed: Initial speed of the snake in segments per second
        """
        # Game configuration
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        self._initial_speed = initial_speed
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(grid_width // 2 * segment_size, 
                            grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        
        self._food = Food(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        
        self._collision = Collision(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        
        # Setup pygame
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
        # Font for score display
        self._font = pygame.font.Font(None, 36)
    
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input and window closing.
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
    
    def _update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(
            self._snake.head, 
            self._food.position
        ):
            # Grow snake and generate new food
            self._snake.grow()
            self._food.generate_food(self._snake.body)
            self._score += 10
        
        # Check for wall collision
        if self._collision.check_wall_collision(self._snake.head):
            self._game_over = True
        
        # Check for self collision
        if self._collision.check_self_collision(
            self._snake.head, 
            self._snake.body
        ):
            self._game_over = True
    
    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 
                          self._segment_size, self._segment_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1],
                      self._segment_size, self._segment_size)
        )
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_text = self._font.render("Game Over! Press R to restart or Q to quit", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()
    
    def _handle_game_over_input(self) -> None:
        """
        Handle input when game is over (restart or quit).
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_r:
                    # Restart game
                    self._restart_game()
                elif event.key == pygame.K_q:
                    # Quit game
                    self._game_over = True
    
    def _restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self._game_over = False
        self._score = 0
        self._snake = Snake(
            initial_position=(self._grid_width // 2 * self._segment_size, 
                            self._grid_height // 2 * self._segment_size),
            segment_size=self._segment_size
        )
        self._food.generate_food(self._snake.body)
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events,
        updating game state, and rendering graphics.
        """
        running = True
        
        while running:
            # Handle events
            if self._game_over:
                self._handle_game_over_input()
            else:
                self._handle_events()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self._clock.tick(self._initial_speed)
            
            # Exit condition
            if self._game_over and not self._game_over:
                running = False