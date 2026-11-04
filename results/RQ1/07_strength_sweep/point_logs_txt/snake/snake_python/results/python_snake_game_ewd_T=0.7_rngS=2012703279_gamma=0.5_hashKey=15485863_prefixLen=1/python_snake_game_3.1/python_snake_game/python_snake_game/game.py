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
    
    This class handles the game loop, user input, and coordination
    between game entities like the snake and food.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Number of horizontal grid segments
            grid_height: Number of vertical grid segments
            segment_size: Size of each grid segment in pixels
            initial_speed: Initial game speed (frames per second)
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.initial_speed = initial_speed
        
        # Game state
        self.snake: Optional[Snake] = None
        self.food: Optional[Food] = None
        self.score: int = 0
        self.game_over: bool = False
        self.paused: bool = False
        
        # Pygame setup
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Initialize game objects
        self._initialize_game_objects()
        
    def _initialize_game_objects(self) -> None:
        """Initialize the snake and food objects."""
        # Create snake at center of screen
        start_x = (self.screen_width // 2 // self.segment_size) * self.segment_size
        start_y = (self.screen_height // 2 // self.segment_size) * self.segment_size
        self.snake = Snake((start_x, start_y), self.segment_size)
        
        # Create food
        self.food = Food(self.grid_width, self.grid_height, self.segment_size)
        
        # Reset game state
        self.score = 0
        self.game_over = False
        self.paused = False
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                elif event.key == pygame.K_SPACE:
                    self.paused = not self.paused
                    
    def update(self) -> None:
        """
        Update game state.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over or self.paused:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if Collision.check_collision(self.snake.head, 
                                   self.food.position, 
                                   self.segment_size):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check boundary collision
        if Collision.check_boundary_collision(self.snake.head,
                                            self.screen_width,
                                            self.screen_height,
                                            self.segment_size):
            self.game_over = True
            
        # Check self collision
        if Collision.check_self_collision(self.snake.segments,
                                        self.segment_size):
            self.game_over = True
            
    def render(self) -> None:
        """
        Render the game state to the screen.
        
        Draws the snake, food, and score display.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw food
        pygame.draw.rect(self.screen, 
                        (255, 0, 0), 
                        self.food.get_rect())
        
        # Draw snake
        for segment in self.snake.segments:
            rect = pygame.Rect(segment[0], segment[1], 
                              self.segment_size, self.segment_size)
            pygame.draw.rect(self.screen, (0, 255, 0), rect)
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self.game_over:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            restart_text = font.render("Press R to restart", True, (255, 255, 255))
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, 
                                                           self.screen_height//2-30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, 
                                                       self.screen_height//2+30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
            
        # Draw paused message
        if self.paused:
            font = pygame.font.Font(None, 72)
            pause_text = font.render("PAUSED", True, (255, 255, 255))
            continue_text = font.render("Press SPACE to continue", True, (255, 255, 255))
            
            # Center the text on screen
            pause_rect = pause_text.get_rect(center=(self.screen_width//2, 
                                                   self.screen_height//2-30))
            continue_rect = continue_text.get_rect(center=(self.screen_width//2, 
                                                         self.screen_height//2+30))
            
            self.screen.blit(pause_text, pause_rect)
            self.screen.blit(continue_text, continue_rect)
            
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game including input handling,
        updating game state, and rendering the display.
        """
        running = True
        
        while running:
            # Handle input
            self.handle_input()
            
            # Process game logic
            self.update()
            
            # Render graphics
            self.render()
            
            # Control game speed
            self.clock.tick(self.initial_speed)
            
            # Check for restart request
            keys = pygame.key.get_pressed()
            if keys[pygame.K_r] and self.game_over:
                self._initialize_game_objects()
                
            # Exit condition
            if self.game_over and not keys[pygame.K_r]:
                running = False
                
        # Clean up
        pygame.quit()
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self.score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self.game_over
        
    def is_paused(self) -> bool:
        """
        Check if the game is currently paused.
        
        Returns:
            True if game is paused, False otherwise
        """
        return self.paused