"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, rendering,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    Manages the game loop, user input handling, rendering,
    and coordination between the snake, food, and collision systems.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 fps: int = 10) -> None:
        """
        Initialize the game with screen size and frame rate.
        
        Args:
            screen_size: Dimensions of the game window (width, height)
            fps: Target frames per second for the game loop
        """
        self.screen_size = screen_size
        self.fps = fps
        
        # Initialize game entities
        self.snake = Snake()
        self.food = Food()
        self.collision = Collision(screen_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Setup pygame
        pygame.init()
        self.screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_events(self) -> None:
        """
        Process user input events.
        
        Handles keyboard input for changing snake direction.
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
                    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_segments = self.snake.segments
        food_position = self.food.position
        
        # Check if snake ate food
        if self.collision.check_collision(snake_segments, food_position):
            self.snake.grow()
            self.score += 1
            self.food.generate_food(snake_segments)
            
        # Check boundary collision
        if self.collision.check_boundary_collision(snake_segments):
            self.game_over = True
            
        # Check self collision
        if self.collision.check_self_collision(snake_segments):
            self.game_over = True
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, score, and game over message.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.segments:
            rect = pygame.Rect(segment[0], segment[1], 
                              self.snake.segment_size, self.snake.segment_size)
            pygame.draw.rect(self.screen, (0, 255, 0), rect)
            
        # Draw the food
        food_rect = self.food.get_rect()
        pygame.draw.rect(self.screen, (255, 0, 0), food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_size[0]//2, 
                                                       self.screen_size[1]//2))
            self.screen.blit(game_over_text, text_rect)
            
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Continues until the game is over, processing events,
        updating game state, and rendering the display.
        """
        running = True
        while running and not self.game_over:
            self.handle_events()
            self.update()
            self.render()
            self.clock.tick(self.fps)
            
        # Keep the game window open after game over
        if self.game_over:
            while True:
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        running = False
                        break
                if not running:
                    break
                self.render()
                self.clock.tick(self.fps)
                
        # Clean up pygame
        pygame.quit()