"""
Game orchestration module for the Snake Game.

This module implements the Game class which manages the overall game lifecycle,
including the game loop, event handling, and coordination between game components.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game components.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20, game_speed: int = 10) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
            game_speed: The speed of the game loop (frames per second)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.game_speed = game_speed
        
        # Initialize pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Initialize game components
        self.snake = Snake((screen_width // 2, screen_height // 2), segment_size)
        self.food = Food(screen_width, screen_height, segment_size)
        self.collision = Collision()
        
        # Game state
        self.score = 0
        self.running = True
        self.clock = pygame.time.Clock()
        
    def handle_events(self) -> None:
        """
        Handle user input events.
        
        Processes keyboard input to change snake direction and handle game quit events.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction("RIGHT")
                    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if Collision.check_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
        # Check for wall collision
        if Collision.check_wall_collision(self.snake, self.screen_width, self.screen_height):
            self.running = False
            
        # Check for self collision
        if Collision.check_self_collision(self.snake):
            self.running = False
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score onto the game display.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(
                self.screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw the food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the flow of the game, including event handling, updating game state,
        and rendering the display.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            self.clock.tick(self.game_speed)
            
        return "game_over"