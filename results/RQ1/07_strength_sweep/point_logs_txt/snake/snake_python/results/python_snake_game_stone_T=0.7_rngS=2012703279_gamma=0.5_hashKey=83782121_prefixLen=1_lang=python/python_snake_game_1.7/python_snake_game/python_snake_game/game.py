"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that manages the game loop and state.
    
    This class orchestrates the interaction between the snake, food,
    and collision detection systems to create a complete game experience.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
            grid_size: Size of each grid cell
            initial_speed: Initial speed of the snake (frames per move)
        """
        # Game parameters
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        self.initial_speed = initial_speed
        
        # Game objects
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width, 
                        screen_height=screen_height)
        self.collision = Collision(grid_size=grid_size, screen_width=screen_width, 
                                  screen_height=screen_height)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.speed = initial_speed
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
    def handle_events(self) -> None:
        """
        Handle pygame events including keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -self.grid_size))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, self.grid_size))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-self.grid_size, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((self.grid_size, 0))
    
    def update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        snake_segments = self.snake.get_body()
        food_position = self.food.get_position()
        
        if self.collision.check_collision(snake_segments, food_position):
            # Snake ate food - grow and generate new food
            self.snake.grow()
            self.food.reset()
            self.score += 10
            
            # Increase speed slightly with each food eaten
            self.speed = max(5, self.initial_speed - self.score // 50)
        
        # Check for collisions
        if self.collision.check_game_over(snake_segments, food_position):
            self.game_over = True
    
    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        snake_segments = self.snake.get_body()
        for segment in snake_segments:
            pygame.draw.rect(self.screen, (0, 255, 0), 
                           pygame.Rect(segment[0], segment[1], 
                                     self.grid_size, self.grid_size))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0), 
                       pygame.Rect(food_pos[0], food_pos[1], 
                                 self.grid_size, self.grid_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, 
                                                      self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events,
        updating game state, and rendering graphics.
        """
        running = True
        
        while running and not self.game_over:
            self.handle_events()
            self.update()
            self.draw()
            
            # Control game speed
            self.clock.tick(60)  # Cap at 60 FPS
            
            # Check for quit event during gameplay
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
        
        # Wait a bit before closing to show game over message
        if self.game_over:
            pygame.time.wait(2000)